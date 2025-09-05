package data_driven_Testing;

import static io.restassured.RestAssured.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

import io.restassured.http.ContentType;

public class AddMultipleProjectTest3 {
	
	@Test(dataProvider = "getData")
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
	@DataProvider
	public Object[][] getData() throws Throwable{
		ExcelUtility elib=new ExcelUtility();
		int rowCount = elib.getRowCount("Project");
		Object[][] objArr=new Object[rowCount][2];
		for(int i=0 ;i<rowCount;i++) {
			objArr[i][0]=elib.getDataFromExcel("Project",i+1 , 0) ;
			objArr[i][1]=elib.getDataFromExcel("Project",i+1 , 1) ;

			
		}
		return objArr;
		
	}

}
