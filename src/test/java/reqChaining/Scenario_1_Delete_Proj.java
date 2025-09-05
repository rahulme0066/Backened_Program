package reqChaining;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import pojoClassUtility.ProjectPojo;

public class Scenario_1_Delete_Proj {
	
	@Test
	public void sampleTest() {
		Random random=new Random();
		int ranInt=random.nextInt(5000);
		
		ProjectPojo pObj = new ProjectPojo("Airtel_"+ranInt, "Created", "RahulKeshari1", 0);
		
		Response resp = given().contentType(ContentType.JSON).body(pObj)
		       .when().post("http://49.249.28.218:8091/addProject");
		resp.then().assertThat().statusCode(201)
		         .log().all();
		
		//capture projectName from the response
		String projectID = resp.jsonPath().get("projectId");
		System.out.println(projectID);
		
		//API-2 delete Project
		given().delete("http://49.249.28.218:8091/project/"+projectID)
		       .then().log().all();
		
	//	resp.jsonPath().get("")
		
	}

}
