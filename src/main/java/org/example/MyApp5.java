package org.example;

import org.apache.hadoop.conf.Configuration;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

import java.io.IOException;

public class MyApp5 {

    public static void main(String[] args) throws IOException {
        SparkSession spark = SparkSession.builder()
                .appName("My Spark Application")
                .master("local[1]")
                .config("spark.hadoop.fs.defaultFS", "hdfs://localhost:9000")
                .getOrCreate();

        Configuration conf = spark.sparkContext().hadoopConfiguration();
        conf.setBoolean("dfs.client.use.datanode.hostname", true);
        conf.setBoolean("dfs.datanode.use.datanode.hostname", true);
        conf.set("fs.defaultFS", "hdfs://namenode:9000");

//        docker exec -it namenode bash
//        cd test
//        hdfs dfs -put report23.csv input

        try {
            String filePath = "/user/root/input/report23.csv";

            Dataset<Row> df = spark.read()
                    .option("header", "true")
                    .option("inferSchema", "true")
                    .option("delimiter", ",")
                    .option("mode", "PERMISSIVE")
                    .csv(filePath);

            System.out.println("Schema of the DataFrame:");
            df.printSchema();

            System.out.println("First 10 rows of the DataFrame:");
            df.show(10, false);

            System.out.println("Total rows: " + df.count());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            spark.close();
        }
    }
}
