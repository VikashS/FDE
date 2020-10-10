package com.data.ingestion.hivedb


object LocalHiveCreation extends App {
  import org.apache.spark.sql.SparkSession

  val sparkSession:SparkSession=SparkSession.builder().
    appName("localHive").master("local[*]").enableHiveSupport().getOrCreate()

  sparkSession.sql("Create database dev_ingestion")


  /*val streamData=sparkSession.read
    .format("csv").option("header", "true").option("delimiter","|").option("inferSchema", "true")
    .load("F://dataFrom//dataforSpark//ecom//a.txt")
  streamData.show(10)*/

}
