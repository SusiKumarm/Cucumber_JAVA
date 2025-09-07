package com.restassureapiautomation;

import io.restassured.RestAssured;

import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class requresDeleteHw3 {


	static RequestSpecification reqspec;

	public static void main(String[] args) {

		//initialize rest assured
		reqspec = RestAssured.given();
		
		//header (API KEY)
				reqspec = reqspec.header("x-api-key","reqres-free-v1");
		
		//mention method req type
		Response response = reqspec.delete("https://reqres.in/api/users/2");

		
	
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


	}


}
