package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForCompleteUpdateTest {
	
	@Test
	public void getDataFromServer() {
		JSONObject jsonObj=new JSONObject();
		jsonObj.put("createdBy", "Rahul keshari");
		jsonObj.put("status", "completed");
		jsonObj.put("teamSize", 0);
		jsonObj.put("projectName", "Rahul_@12390");
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
		
		Response resp = req.put("http://49.249.28.218:8091/project/NH_PROJ_487");
		resp.then().log().all();
		resp.then().assertThat().statusCode(200);



		
		
		
	}

}
