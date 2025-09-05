package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class QueryParameterTest {
	
	@Test
	public void SampleTest() {
		//{projectId}
		given()
		//.queryParam("createdBy", "RahulKeshari1")
		   .when().get("http://49.249.28.218:8091/project?projectId=NH_PROJ_1909")
		             .then().log().all();
//This query parameter is used for searching
}


}
