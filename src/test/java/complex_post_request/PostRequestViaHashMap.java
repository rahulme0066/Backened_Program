package complex_post_request;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PostRequestViaHashMap {
	
	@Test
	public void PostDataToServer() {
		HashMap<String, Object> hm=new HashMap();
		hm.put("createdBy", "Rahul");
		hm.put("projectName", "Rahul@12345");
		hm.put("status", "Completed");
		hm.put("teamSize", 10);
		
		given().contentType(ContentType.JSON).body(hm).when().post("http://49.249.28.218:8091/addProject").then()
	     .assertThat().statusCode(201).log().all();
  
		
	}

}
