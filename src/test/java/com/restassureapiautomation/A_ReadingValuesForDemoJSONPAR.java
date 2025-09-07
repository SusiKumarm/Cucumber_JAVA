package com.restassureapiautomation;

import java.io.FileNotFoundException;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class A_ReadingValuesForDemoJSONPAR
{

	public static void main(String[] args) throws IOException, ParseException {
	
		
	    FileReader r=new FileReader("C:\\Users\\Aysegul Akdeniz\\eclipse-workspace\\"
	    		+ "MarccucumberApi\\src\\main\\resources\\ListUserHwk.json");
	    //E:\Interview\EbackUp Program Eclipse\eclipse-workspace\MarccucumberApi\src\main\resources\ListUserHwk.json
	
		JSONParser  jsonparser=new JSONParser();
		Object parse = jsonparser.parse(r);
		
		JSONObject jsonObj=(JSONObject)parse;
		
		System.out.println(jsonObj.get("page"));
		System.out.println(jsonObj.get("per_page"));
		System.out.println(jsonObj.get("total"));
		System.out.println(jsonObj.get("total_pages"));
		
		//System.out.println(jsonObj.get("data"));//it is placed inside JSON array,, 
		//only print entire value get cannot be used.
		
		
		Object dataObj = jsonObj.get("data"); // data placed inside the JSON array spo we need class caste it
		JSONArray a =(JSONArray)dataObj;
		
		
		//System.out.println(a.get(0));//printing first list of array
		//for printing entire we need to create for loop
		
		for (int i = 0; i <a.size(); i++) {
			
			Object Getobj = a.get(i);
			JSONObject jsonGetObject=(JSONObject)Getobj;
			
			System.out.println(jsonGetObject.get("id"));
			System.out.println( jsonGetObject.get("email"));
			System.out.println(jsonGetObject.get("first_name"));
			System.out.println( jsonGetObject.get("last_name"));
			System.out.println(jsonGetObject.get("avatar"));
      }
		
		
		System.out.println("inside support");
		Object supportObj = jsonObj.get("support"); 
		//inside support object we have JSONOBJECT curly braces
		JSONObject supportjsonObj=(JSONObject)supportObj ;
		
		
		System.out.println(supportjsonObj.get("url"));
		System.out.println(supportjsonObj.get("text"));
	}
}
