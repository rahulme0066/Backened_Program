package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class SampleTestForPartialUpdateTest {
	
	@Test
	public void partialUpdateDataToServer() {
		JSONObject jsonObj=new JSONObject();
		jsonObj.put("createdBy", "Rahul");
		jsonObj.put("status", "completed");
		jsonObj.put("teamSize", 0);
		jsonObj.put("projectName", "Rahul_@123");
		
		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).when().post("http://49.249.28.218:8091/addProject").then()
		     .assertThat().statusCode(201).log().all();
	   
	}

}
