package authTest;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class BearerTokenAuthTest {
	
	
	@Test
	public void BearerTokenAuthTest(){
		
		given()
		       .auth().oauth2(DEFAULT_BODY_ROOT_PATH)
		         .log().all()
		            .when()
		                .get("");
		
	}

}
