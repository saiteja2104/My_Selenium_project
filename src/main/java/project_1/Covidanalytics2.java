package project_1;

import org.apache.spark.sql.*;
import org.apache.spark.sql.types.*;
import static org.apache.spark.sql.functions.*;
import org.apache.spark.ml.feature.VectorAssembler;
import org.apache.spark.ml.regression.LinearRegression;
import org.apache.spark.ml.regression.LinearRegressionModel;
import org.apache.spark.ml.evaluation.RegressionEvaluator;

public class Covidanalytics2 {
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

	        Dataset<Row> hosp = spark.read().option("header", true).option("inferSchema", true).csv(hospCsv)
	                .filter("indicator = 'Daily hospital occupancy'")
	                .filter("entity = 'India'")
	                .selectExpr("date", "cast(value as double) as hospital_occupancy")
	                .withColumn("date", to_date(col("date"), "yyyy-MM-dd"));

	        Dataset<Row> deaths = loadWideCsv(spark, deathsCsv, "deaths");
	        Dataset<Row> recovered = loadWideCsv(spark, recoveredCsv, "recovered");

	        Dataset<Row> merged = deaths.join(recovered, "date");
	        Dataset<Row> full = merged.join(hosp, "date");

	        Dataset<Row> policy = spark.read().option("header", true).option("inferSchema", true).csv(policyCsv)
	                .filter("CountryName = 'India'")
	                .selectExpr("cast(Date as string) as raw_date", "StringencyIndex")
	                .withColumn("date", to_date(col("raw_date"), "yyyyMMdd"))
	                .drop("raw_date")
	                .withColumn("StringencyIndex", col("StringencyIndex").cast("double"));

	        Dataset<Row> result = full.join(policy, "date")
	                .na().drop(); // Drop rows with nulls

	        VectorAssembler assembler = new VectorAssembler()
	                .setInputCols(new String[]{"deaths", "recovered", "StringencyIndex"})
	                .setOutputCol("features");

	        Dataset<Row> modelInput = assembler.transform(result)
	                .select("features", "hospital_occupancy")
	                .withColumnRenamed("hospital_occupancy", "label");

	        Dataset<Row>[] splits = modelInput.randomSplit(new double[]{0.8, 0.2}, 12345);
	        Dataset<Row> trainingData = splits[0];
	        Dataset<Row> testData = splits[1];

	        LinearRegression lr = new LinearRegression();
	        LinearRegressionModel model = lr.fit(trainingData);

	        Dataset<Row> predictions = model.transform(testData);
	        predictions.select("features", "label", "prediction").show(10);

	        RegressionEvaluator evaluator = new RegressionEvaluator()
	                .setLabelCol("label")
	                .setPredictionCol("prediction")
	                .setMetricName("rmse");

	        double rmse = evaluator.evaluate(predictions);
	        System.out.println("Root Mean Squared Error (RMSE) on test data = " + rmse);
	        System.out.println("Model Coefficients: " + model.coefficients());
	        System.out.println("Model Intercept: " + model.intercept());

	        spark.stop();
	    }

	    private static Dataset<Row> loadWideCsv(SparkSession spark, String path, String label) {
	        Dataset<Row> df = spark.read().option("header", true).csv(path);
	        df = df.filter("Country/Region = 'India'")
	               .drop("Lat", "Long", "Province/State");

	        String[] dateCols = java.util.Arrays.copyOfRange(df.columns(), 1, df.columns().length);

	        Dataset<Row> stacked = df.selectExpr("stack(" + dateCols.length + ", " +
	                String.join(", ", java.util.Arrays.stream(dateCols)
	                        .map(c -> "'" + c + "', " + c + "")
	                        .toArray(String[]::new)) + ") as (date, value)")
	                .withColumn("date", to_date(col("date"), "M/d/yy"))
	                .withColumn(label, col("value").cast("double"))
	                .groupBy("date")
	                .agg(sum(label).alias(label));

	        return stacked;
	    }

}
