package com.apie;

import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Practiceee {

    @Test
    public void testGetApi() {
        // Base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Sending GET request to /todos endpoint
        Response response = RestAssured
                                .given()
                                .when()
                                .get("/todos");

        // Print the response body for reference (optional)
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Validate that the status code is 200 (OK)
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "Correct status code returned");

        // Validate content type
        String contentType = response.getContentType();
        Assert.assertEquals(contentType, "application/json; charset=utf-8", "Correct Content-Type returned");

        // Extract and validate the response whose id is 4
        String titleForId4 = response.jsonPath().getString("find { it.id == 4 }.title");

        // Validate that the title is not null and print it
        Assert.assertNotNull(titleForId4, "Title should not be null for ID 4");
        System.out.println("Title for ID 4: " + titleForId4);
    }
}



