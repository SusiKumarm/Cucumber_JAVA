package com.restassureapiautomation;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class PosteeTest {


	static RequestSpecification reqspec;

	public static void main(String[] args) {

		//initialize rest assured
		reqspec = RestAssured.given();
		//header (API KEY)
		//reqspec = reqspec.header("x-api-key","reqres-free-v1");
		 // ✅ set Content-Type as JSON
		
		
        reqspec = reqspec.contentType(ContentType.JSON);
		
		//passing body which we are sending
		reqspec= reqspec.body("{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 16\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2019,\r\n"
				+ "      \"price\": 1849.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}");
		

		//mention method req type
		Response response = reqspec.post("https://api.restful-api.dev/objects");

		//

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
