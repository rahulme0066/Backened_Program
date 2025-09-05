package typesParameter;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class FormParameterTest {
	
	@Test
	public void SampleTest() {
		//{projectId}
		given().formParam("createdBy", "RahulKeshari1").log().all()
		   .when().post("http://49.249.28.218:8091/project")
		             .then().log().all();

}


}
