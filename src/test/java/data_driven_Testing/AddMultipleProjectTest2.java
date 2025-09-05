package data_driven_Testing;

import static io.restassured.RestAssured.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class AddMultipleProjectTest2 {
	
	@Test(dataProvider ="getData" )
	public void sampleTest(String pName,String status) {
	//	String pName="Rahul_@12";
	//	String status="Created";
		
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"string\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		given().contentType(ContentType.JSON)
		       .body(reqBody)
		       .when().post("http://49.249.28.218:8091/addProject")
		             .then().log().all();
	}
	
	@DataProvider()
	public Object[][] getData(){
		Object[][] objArr=new Object[3][2];
		
		objArr[0][0]="AirShow_1";
		objArr[0][1]="Created";
		
		objArr[1][0]="AirShow_2";
		objArr[1][1]="Created";
		
		objArr[2][0]="AirShow_3";
		objArr[2][1]="Created";
		
		return objArr;
		
	}

}
