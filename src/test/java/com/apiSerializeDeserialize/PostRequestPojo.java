package com.apiSerializeDeserialize;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class PostRequestPojo {
	

	static RequestSpecification reqspec;
    public static void main(String[] args) throws Exception {

    	 // Create request object
        Product product = new Product();
        product.setName("Apple MacBook Pro 16");

        ProductData data = new ProductData();
        data.setYear(2019);
        data.setPrice(1849.99);
        data.setCpuModel("Intel Core i9");
        data.setHardDiskSize("1 TB");

        product.setData(data);

        // Convert POJO to JSON
        ObjectMapper mapper = new ObjectMapper();
        String jsonBody = mapper.writeValueAsString(product);

        System.out.println("Request Body: " + jsonBody);

        // Send Request
        RequestSpecification reqspec = RestAssured.given();
        
        
		
		
        reqspec = reqspec.contentType(ContentType.JSON);
        
    	//header (API KEY)
		reqspec = reqspec.header("x-api-key","reqres-free-v1");
		
		
    
        reqspec.body(jsonBody);

        Response response = reqspec.post("https://api.restful-api.dev/objects");

        System.out.println("Response Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());

    }
}
