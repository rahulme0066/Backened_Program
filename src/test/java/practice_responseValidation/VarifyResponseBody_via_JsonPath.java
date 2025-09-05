package practice_responseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class VarifyResponseBody_via_JsonPath {
	
	@Test
	public void sampleTest1() {
		Response resp=given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
		resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
	//	resp.then().assertThat().body("content[0].projectId",Matchers.equalTo("NH_PROJ_571"));
		
		int data=resp.jsonPath().get("numberOfElements");
		System.out.println(data);
		
		 boolean data1 = resp.jsonPath().get("pageable.sort.unsorted");
		System.out.println(data1);
		
		String data3 = resp.jsonPath().get("content[0].projectId");
		System.out.println(data3);
		System.out.println("=================================");
		//Object data4 = resp.jsonPath().get("content.projectId");
		//System.out.println(data4);
		
		List<String>data4 = resp.jsonPath().get("content.projectId");
		for(String id:data4) {
			System.out.println(id);
		}
		
		
		
	}

}
