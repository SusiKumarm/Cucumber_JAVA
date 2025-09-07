package com.apiSerializeDeserialize;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

//ProductData.java
public class ProductData {
 private int year;
 private double price;
 
 
 @JsonProperty("CPU model")   // Match exact API field
 private String cpuModel;

 @JsonProperty("Hard disk size") // Match exact API field
 private String hardDiskSize;
 // Getters & Setters
 public int getYear() { return year; }
 public void setYear(int year) { this.year = year; }

 public double getPrice() { return price; }
 public void setPrice(double price) { this.price = price; }

 public String getCpuModel() { return cpuModel; }
 public void setCpuModel(String cpuModel) { this.cpuModel = cpuModel; }

 public String getHardDiskSize() { return hardDiskSize; }
 public void setHardDiskSize(String hardDiskSize) { this.hardDiskSize = hardDiskSize; }
 
 
}
