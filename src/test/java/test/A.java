package test;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class A {
	
	@Test
	public void getRequestTest() {
		
		Response resp = RestAssured.get("https://reqres.in/api/users?page=2");
		resp.then().log().all();
//		resp.prettyPrint();
		//System.out.println(resp.prettyPrint());
	}

}
