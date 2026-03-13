package org.example;

import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import org.apache.spark.sql.SparkSession;

import java.util.Arrays;
import java.util.List;

public class MyApp1 {

    public static void main(String[] args) throws InterruptedException {
        SparkSession spark = SparkSession
                .builder()
                .master("local[1]")
                .appName("SparkByexamples.com")
                .getOrCreate();

        JavaSparkContext jsc = new JavaSparkContext(spark.sparkContext());

        JavaRDD<Integer> rdd = jsc.parallelize(Arrays.asList(1, 2, 3));

        long count = rdd.count();
        System.out.println("Count: " + count);

        List<Integer> collected = rdd.collect();

        collected.forEach(System.out::println);

//        Thread.sleep(20_000);

        jsc.stop();
        spark.stop();
    }
}
