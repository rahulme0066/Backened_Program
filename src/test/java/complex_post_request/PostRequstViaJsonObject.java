package complex_post_request;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;

public class PostRequstViaJsonObject {
	
	@Test
	public void PostDataToServer() {
		JSONObject jsonObj=new JSONObject();
		jsonObj.put("createdBy", "Rahul");
		jsonObj.put("status", "completed");
		jsonObj.put("teamSize", 0);
		jsonObj.put("projectName", "Rahul_@12301");
		
		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).when().post("http://49.249.28.218:8091/addProject").then()
		     .assertThat().statusCode(201).log().all();
	 
	}
			
	}


