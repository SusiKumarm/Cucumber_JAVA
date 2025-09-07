package com.stepdef;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.Assert;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import cucumber.api.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ReqresUserSteps {

    static RequestSpecification reqspec;
    static Response response;

    @Given("I set the base URI for the Reqres API")
    public void setBaseURI() {
        RestAssured.baseURI = "https://reqres.in";
        reqspec = RestAssured.given();
        reqspec.header("Content-Type", "application/json");
    }

    @Given("I set query parameter {string} as {string}")
    public void setQueryParameter(String key, String value) {
        reqspec.queryParam(key, value);
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = reqspec.get(endpoint);
        System.out.println("Response Body: " + response.getBody().asPrettyString());
    }

    @Then("the response status code should be {int}")
    public void validateStatusCode(int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code validation failed");
    }

    @Then("the response should contain the user with first_name {string}")
    public void validateUserFirstName(String expectedFirstName) throws ParseException {
        String body = response.getBody().asString();

        JSONParser parser = new JSONParser();
        JSONObject jsonObject = (JSONObject) parser.parse(body);
        JSONObject data = (JSONObject) jsonObject.get("data");

        String actualFirstName = (String) data.get("first_name");
        System.out.println("First Name from API: " + actualFirstName);

        Assert.assertEquals(actualFirstName, expectedFirstName, "First name validation failed");
    }
}
