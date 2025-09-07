package com.apie;

import java.io.File;


import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Execution {


	public static void main(String[] args) throws StreamReadException, DatabindException, IOException  {

//		File file=new 
//				File("C:\\Users\\Aysegul Akdeniz\\eclipse-workspace"
//						+ "\\Marccucumber\\src\\main\\resources\\com\\MapperRead.json");
		File file=new 
				File("E:\\Interview\\EbackUp Program Eclipse\\eclipse-workspace\\MarccucumberApi\\src\\main\\resources\\com\\MapperRead.json");
		              //E:\Interview\EbackUp Program Eclipse\eclipse-workspace\MarccucumberApi\src\main\resources\com\MapperRead.json
		
		

		ObjectMapper mapper=new ObjectMapper();
		DataObjectMapper readValue = mapper.readValue(file, DataObjectMapper.class);

		System.out.println(readValue.getEmail());
		System.out.println(readValue.getFirst_name());
		System.out.println(readValue.getLast_name());
		System.out.println(readValue.getId());
	
	}
}
