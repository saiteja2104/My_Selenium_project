package project_1;
import org.apache.spark.sql.*;
import org.apache.spark.sql.types.*;
import static org.apache.spark.sql.functions.*;
import org.apache.spark.ml.feature.VectorAssembler;
import org.apache.spark.ml.regression.LinearRegression;
import org.apache.spark.ml.regression.LinearRegressionModel;
import org.apache.spark.ml.evaluation.RegressionEvaluator;

public class CovidAnalytics {
	public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("COVID19 Trends Project")
                .master("local[*]")
                .getOrCreate();

        // Paths to datasets
        String basePath = "C:/Users/HOME/Downloads/projectpathcode/";
        String deathsCsv = basePath + "time_series_covid19_deaths_global.csv";
        String recoveredCsv = basePath + "time_series_covid19_recovered_global.csv";
        String hospCsv = basePath + "covid-hospitalizations.csv";
        String policyCsv = basePath + "OxCGRT_compact_national_v1.csv";

        // Load hospitalization data
        Dataset<Row> hosp = spark.read().option("header", true).csv(hospCsv)
                .filter("indicator='Daily hospital occupancy'")
                .filter("entity = 'India'")
                .selectExpr("date", "cast(value as double) as hospital_occupancy")
                .withColumn("date", to_date(col("date"), "yyyy-MM-dd"));

        // Load deaths
        Dataset<Row> deaths = loadWideCsv(spark, deathsCsv, "deaths");

        // Load recoveries
        Dataset<Row> recovered = loadWideCsv(spark, recoveredCsv, "recovered");

        // Merge deaths and recoveries
        Dataset<Row> merged = deaths.join(recovered, new String[]{"date"}, "outer");

        // Merge hospitalizations
        Dataset<Row> full = merged.join(hosp, "date");

        // Load policy dataset
        Dataset<Row> policy = spark.read().option("header", true).csv(policyCsv)
                .filter("CountryName = 'India'")
                .selectExpr("cast(Date as string) as raw_date", "StringencyIndex")
                .withColumn("date", to_date(col("raw_date"), "yyyyMMdd"))
                .drop("raw_date")
                .withColumn("StringencyIndex", col("StringencyIndex").cast("double"));

        // Final combined dataset
        Dataset<Row> result = full.join(policy, "date")
                .na().drop();

        // Assemble features for regression
        VectorAssembler assembler = new VectorAssembler()
                .setInputCols(new String[]{"deaths", "recovered", "StringencyIndex"})
                .setOutputCol("features");

        Dataset<Row> modelInput = assembler.transform(result)
                .select("features", "hospital_occupancy")
                .withColumnRenamed("hospital_occupancy", "label");

        // Train/Test Split
        Dataset<Row>[] splits = modelInput.randomSplit(new double[]{0.8, 0.2}, 12345);
        Dataset<Row> trainingData = splits[0];
        Dataset<Row> testData = splits[1];

        // Linear Regression Model
        LinearRegression lr = new LinearRegression();
        LinearRegressionModel model = lr.fit(trainingData);

        // Evaluate Model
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
        df = df.filter(col("Country/Region").equalTo("India"))
               .drop("Lat", "Long", "Province/State");

        Dataset<Row> stacked = df.selectExpr("stack(" + (df.columns().length - 1) +
                ", " + String.join(", ",
                java.util.Arrays.stream(df.columns()).skip(1)
                        .map(c -> "'" + c + "', " + c + "").toArray(String[]::new)) + ") as (date, value)")
                .withColumn("date", to_date(col("date"), "M/d/yy"))
                .withColumnRenamed("value", label)
                .groupBy("date")
                .agg(sum(label).alias(label));

        return stacked;
    }

}
