package org.example;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.types.StructField;
import org.apache.spark.sql.types.StructType;

import java.util.Arrays;
import java.util.List;

import static org.apache.spark.sql.RowFactory.create;
import static org.apache.spark.sql.types.DataTypes.IntegerType;
import static org.apache.spark.sql.types.DataTypes.StringType;
import static org.apache.spark.sql.types.DataTypes.createStructField;
import static org.apache.spark.sql.types.DataTypes.createStructType;

public class MyApp3 {

    public static void main(String[] args) {
        SparkSession spark = SparkSession
                .builder()
                .master("local[1]")
                .appName("SparkByexamples.com")
                .getOrCreate();

        List<Row> data = Arrays.asList(
                create("James", "", "Smith", "1991-04-01", "M", 3000),
                create("Michael", "Rose", "", "2000-05-19", "M", 4000),
                create("Robert", "", "Williams", "1978-09-05", "M", 4000),
                create("Maria", "Anne", "Jones", "1967-12-01", "F", 4000),
                create("Jen", "Mary", "Brown", "1980-02-17", "F", -1)
        );

        List<StructField> fields = Arrays.asList(
                createStructField("firstname", StringType, true),
                createStructField("middlename", StringType, true),
                createStructField("lastname", StringType, true),
                createStructField("dob", StringType, true),
                createStructField("gender", StringType, true),
                createStructField("salary", IntegerType, true)
        );

        StructType schema = createStructType(fields);

        Dataset<Row> df = spark.createDataFrame(data, schema);

        df.show();

        spark.stop();
    }
}
