package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForDeleteTest {
	
	@Test
	public void postDataFromServer() {
		JSONObject jsonObj=new JSONObject();
		jsonObj.put("createdBy", "Rahul");
		jsonObj.put("status", "completed");
		jsonObj.put("teamSize", 0);
		jsonObj.put("projectName", "Rahul_@123");
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
		
		Response resp = req.post("http://49.249.28.218:8091/addProject");
		resp.then().log().all();
		resp.then().assertThat().statusCode(201);



		
		
		
	}

}
