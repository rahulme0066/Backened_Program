package com.sample.crud.withoutBdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SampleTestForReadTest {
	
	@Test
	public void postDataToServer() {
		
		Response resp = RestAssured.get("http://49.249.28.218:8091/projects");
//		System.out.println(resp.asString());
		System.out.println(resp.prettyPrint());

		
	}

}
