package com.apie;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Jexecution {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
//		File f=new File("E:\\Interview\\EbackUp\\eclipse-workspace\\MarccucumberApi\\src\\main\\resources\\"
//				+ "new.json");
//		
		File file=new 
				File("E:\\Interview\\EbackUp Program Eclipse\\eclipse-workspace\\MarccucumberApi\\src\\main\\resources\\com\\newCreated.json");
		         
		
		//E:\Interview\EbackUp\eclipse-workspace\MarccucumberApi\src\main\resources\new.json
		
		ObjectMapper om=new ObjectMapper();
		
		Jread j=new Jread("susi","kumar","sm@gmail");
		
		om.writeValue(file,Jread.class);
		
	
		
	}
	
	
	
}
