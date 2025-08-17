package project_1;
import org.apache.spark.sql.*;
import org.apache.spark.sql.types.*;
import static org.apache.spark.sql.functions.*;
import org.apache.spark.ml.feature.VectorAssembler;
import org.apache.spark.ml.regression.LinearRegression;
import org.apache.spark.ml.regression.LinearRegressionModel;
import org.apache.spark.ml.evaluation.RegressionEvaluator;

public class CovidAnalytics1 {
	  public static void main(String[] args) {
	        SparkSession spark = SparkSession.builder()
	                .appName("COVID19 Trends Project")
	                .master("local[*]")
	                .getOrCreate();

	        String basePath = "C:/Users/HOME/Downloads/projectpathcode/";
	        String deathsCsv = basePath + "time_series_covid19_deaths_global.csv";
	        String recoveredCsv = basePath + "time_series_covid19_recovered_global.csv";
	        String hospCsv = basePath + "covid-hospitalizations.csv";
	        String policyCsv = basePath + "OxCGRT_compact_national_v1.csv";

	        // Load hospitalization data (India only)
	        Dataset<Row> hosp = spark.read().option("header", true).csv(hospCsv)
	                .filter(col("indicator").equalTo("Daily hospital occupancy"))
	                .filter(col("entity").equalTo("India"))
	                .selectExpr("date", "cast(value as double) as hospital_occupancy")
	                .withColumn("date", to_date(col("date"), "yyyy-MM-dd"));

	        // Load deaths and recoveries (India only)
	        Dataset<Row> deaths = loadWideCsv(spark, deathsCsv, "deaths");
	        Dataset<Row> recovered = loadWideCsv(spark, recoveredCsv, "recovered");

	        // Merge datasets
	        Dataset<Row> merged = deaths.join(recovered, new String[]{"date"}, "outer");
	        Dataset<Row> full = merged.join(hosp, "date");

	        // Load government policy data (India only)
	        Dataset<Row> policy = spark.read().option("header", true).csv(policyCsv)
	                .filter(col("CountryName").equalTo("India"))
	                .selectExpr("cast(Date as string) as raw_date", "StringencyIndex_Average as StringencyIndex")
	                .withColumn("date", to_date(col("raw_date"), "yyyyMMdd"))
	                .drop("raw_date")
	                .withColumn("StringencyIndex", col("StringencyIndex").cast("double"));

	        // Final join with policy data
	        Dataset<Row> result = full.join(policy, "date").na().drop();

	        // Prepare features for regression
	        VectorAssembler assembler = new VectorAssembler()
	                .setInputCols(new String[]{"deaths", "recovered", "StringencyIndex"})
	                .setOutputCol("features");

	        Dataset<Row> modelInput = assembler.transform(result)
	                .select("features", "hospital_occupancy")
	                .withColumnRenamed("hospital_occupancy", "label");

	        // Train/Test Split
	        Dataset<Row>[] splits = modelInput.randomSplit(new double[]{0.8, 0.2}, 42);
	        Dataset<Row> trainingData = splits[0];
	        Dataset<Row> testData = splits[1];

	        // Train regression model
	        LinearRegression lr = new LinearRegression();
	        LinearRegressionModel model = lr.fit(trainingData);

	        // Predict and evaluate
	        Dataset<Row> predictions = model.transform(testData);
	        predictions.select("features", "label", "prediction").show(10);

	        RegressionEvaluator evaluator = new RegressionEvaluator()
	                .setLabelCol("label")
	                .setPredictionCol("prediction")
	                .setMetricName("rmse");

	        double rmse = evaluator.evaluate(predictions);
	        System.out.println("Root Mean Squared Error (RMSE): " + rmse);
	        System.out.println("Coefficients: " + model.coefficients());
	        System.out.println("Intercept: " + model.intercept());

	        spark.stop();
	    }

	  private static Dataset<Row> loadWideCsv(SparkSession spark, String path, String label) {
		    Dataset<Row> df = spark.read().option("header", true).csv(path)
		            .filter(col("Country/Region").equalTo("India"))
		            .drop("Lat", "Long", "Province/State");

		    String[] allColumns = df.columns();
		    String[] dateColumns = java.util.Arrays.copyOfRange(allColumns, 1, allColumns.length);

		    // Print a few raw date values
		    for (int i = 0; i < Math.min(5, dateColumns.length); i++) {
		        df.select(dateColumns[i]).show(1, false);
		    }

		    String stackExpr = String.join(", ",
		            java.util.Arrays.stream(dateColumns)
		                    .map(c -> "'" + c + "', `" + c + "`").toArray(String[]::new));

		    Dataset<Row> stacked = df.selectExpr("stack(" + dateColumns.length + ", " + stackExpr + ") as (date_str, value)")
		            .withColumn(
		                "date",
		                coalesce(
		                    to_date(col("date_str"), "M/d/yy"),
		                    to_date(col("date_str"), "MM-dd-yyyy"),
		                    to_date(col("date_str"), "yyyy-MM-dd")
		                )
		            )
		            .withColumn(label, col("value").cast("double"))
		            .drop("date_str") // Drop the original string date column
		            .groupBy("date")
		            .agg(sum(label).alias(label));

		    stacked.show(5, false); // Show a few rows after date conversion
		    stacked.printSchema();

		    return stacked;
		}

}
