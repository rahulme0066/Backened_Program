package practice_responseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VarifyData_ComplexJsonPath {
	
	@Test
	public void sampleTest() {
		
		Response resp=given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
	//	resp.jsonPath().get("content.projectId");
	//	List<String> list = JsonPath.read(resp.asString(), "content[*].projectId");
//		for(String data:list) {
//			System.out.println(data);
//			
//		
//		}
		List<String> list1 = JsonPath.read(resp.asString(), ".content[*].[?(@.projectName=='TaSa_9')].projectId");
		String actProjectID = list1.get(0);
		Assert.assertEquals(actProjectID, "NH_PROJ_561");
		
		
	}
	

}
