package complex_serialize;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Run3_deserPojo2 {

	public static void main(String[] args) throws Throwable, DatabindException, IOException  {
		
		ObjectMapper objM=new ObjectMapper();
		Project pObj = objM.readValue(new File("./Complex.json"),Project.class);
		System.out.println(pObj.getProjectName());
		System.out.println(pObj.getProjectStatus());
		System.out.println(pObj.getTeamMember());
		System.out.println(pObj.getPmObj());





	}

}
