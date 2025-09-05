package data_driven_Testing;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class AddMultipleProjectTest {
	
	@Test
	public void sampleTest() {
		String pName="Rahul_@12";
		String status="Created";
		
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"string\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		given().contentType(ContentType.JSON)
		       .body(reqBody)
		       .when().post("http://49.249.28.218:8091/addProject")
		             .then().log().all();
	}

}
