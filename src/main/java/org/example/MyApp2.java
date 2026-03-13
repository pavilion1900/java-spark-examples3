package org.example;

import org.apache.spark.SparkContext;
import org.apache.spark.rdd.RDD;
import org.apache.spark.sql.SparkSession;
import scala.collection.JavaConverters;
import scala.collection.immutable.Seq;

import java.util.Arrays;

public class MyApp2 {

    public static void main(String[] args) {
        SparkSession spark = SparkSession
                .builder()
                .master("local[1]")
                .appName("SparkByexamples.com")
                .getOrCreate();

        SparkContext sc = spark.sparkContext();

        Seq<Integer> scalaSeq = JavaConverters.asScalaIteratorConverter(Arrays.asList(1, 2, 3).iterator())
                .asScala().toSeq();

        RDD<Integer> rdd = sc.parallelize(
                scalaSeq,
                sc.defaultParallelism(),
                scala.reflect.ClassTag$.MODULE$.apply(Integer.class)
        );

        long count = rdd.count();
        System.out.println("Count: " + count);
        System.out.println(rdd.collect());

        sc.stop();
        spark.stop();
    }
}
