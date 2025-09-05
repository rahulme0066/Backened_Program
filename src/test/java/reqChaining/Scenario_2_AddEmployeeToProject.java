package reqChaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClassUtility.EmployeePojo;
import pojoClassUtility.ProjectPojo;

public class Scenario_2_AddEmployeeToProject {
	
	@Test
	public void SampleTest() {
		Random random =new Random();
		          int ranNum= random.nextInt(5000);
		          ProjectPojo pObj = new ProjectPojo("Airtel_"+ranNum, "Created", "RahulKeshari1", 0);    
		      	
		  		Response resp = given().contentType(ContentType.JSON).body(pObj)
		  		       .when().post("http://49.249.28.218:8091/addProject");
		  		resp.then().assertThat().statusCode(201)
		  		         .and()
		  		         .assertThat().body("msg", Matchers.equalTo("Successfully Added"))
		  		                .log().all();
		  		
		  		//capture projectName from the response
		  		
		  		String projName = resp.jsonPath().get("projectName");
		  		System.out.println(projName);
		  		
		  		EmployeePojo empObj=new EmployeePojo("Engineer","03/12/1993","rahul0066@gmail.com" ,"user_"+ranNum, 10,"8527225153", projName, "Roll_Employee","user_"+ranNum);
		  		given().contentType(ContentType.JSON).body(empObj)
		  		    .when().post("http://49.249.28.218:8091/employees")
		  		        .then().assertThat().statusCode(201).log().all();
	}

}
