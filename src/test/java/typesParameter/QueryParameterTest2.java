package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class QueryParameterTest2 {
	
	@Test
	public void SampleTest() {
		//{projectId}
		given()
		.queryParam("manager", "RahulKeshari1")
		   .when().log().all().get("http://49.249.28.218:8091/project")
		             .then().log().all();
//This query parameter is used for filtering
}


}
