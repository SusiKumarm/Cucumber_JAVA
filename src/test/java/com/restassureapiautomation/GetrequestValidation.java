package com.restassureapiautomation;

import org.json.simple.JSONObject;

import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;



public class GetrequestValidation {


	static RequestSpecification reqspec;


	@Test
	public void Validation() throws ParseException {
		// TODO Auto-generated method stub
		//initialize rest assured
		reqspec = RestAssured.given();

		//header (API KEY)
		reqspec = reqspec.header("x-api-key","reqres-free-v1");
		
		
		//pass the query parameter
		//https://reqres.in/api/users?page=2 // api endpoint
		reqspec.queryParam("page", "2");


		//mention method req type
		//https://reqres.in/
		//https://reqres.in/api/users/2
		Response response = reqspec.get("https://reqres.in/api/users/2");

		//status
		int statusCode = response.statusCode();
		System.out.println(statusCode);

		//getbody
		ResponseBody body = response.getBody();

		//printing
		String asString = body.asString(); //cponverting to string
		System.out.println("body as string" + asString );

		//printingh in json
		String asPrettyString = body.asPrettyString();
		System.out.println("body as json" +  asPrettyString);


		System.out.println("-------------VALIDATION----------");



		//validation
		JSONParser jsonParser=new JSONParser();
		Object parse = jsonParser.parse(asString);

		JSONObject jsonObject=(JSONObject)parse;
		Object data = jsonObject.get("data");

		JSONObject insideData=(JSONObject)data;
		Object firstnName = insideData.get("first_name");

		String fName=(String)firstnName;
		System.out.println("firstName " + fName);

		Assert.assertEquals(fName,"Janet","validation verified");



	}
}
