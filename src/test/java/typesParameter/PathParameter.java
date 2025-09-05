package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class PathParameter {
	@Test
	public void SampleTest() {
		//{projectId}
		given().pathParam("projectId", "NH_PROJ_1909")
		   .when().get("http://49.249.28.218:8091/project/{projectId}")
		             .then().log().all();

}

}
