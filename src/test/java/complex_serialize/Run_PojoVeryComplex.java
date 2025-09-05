package complex_serialize;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project1 {
	private String projectName;
	private String projectStatus;
	List<String> teamMember;
	private List<ProjectManager1> pmObj;
public Project1(){
		
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getProjectStatus() {
		return projectStatus;
	}
	public void setProjectStatus(String projectStatus) {
		this.projectStatus = projectStatus;
	}
	public List<String> getTeamMember() {
		return teamMember;
	}
	public void setTeamMember(List<String> teamMember) {
		this.teamMember = teamMember;
	}
	public List<ProjectManager1> getPmObj() {
		return pmObj;
	}
	public void setPmObj(List<ProjectManager1> pmObj) {
		this.pmObj = pmObj;
	}
	
	public Project1(String projectName, String projectStatus, List<String> teamMember, List<ProjectManager1> pmObj) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamMember = teamMember;
		this.pmObj = pmObj;
	}

}



public class Run_PojoVeryComplex {
	
	

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		List<String> lst=new ArrayList<String>();
		lst.add("john");
		lst.add("devid");
		lst.add("Steva");
		ProjectManager1 pm=new ProjectManager1("Sagar", "tp01");
		ProjectManager1 pm1=new ProjectManager1("Sagar02", "tp03");
		List<ProjectManager1> lst1=new ArrayList<ProjectManager1>();
		lst1.add(pm1);
		lst1.add(pm);
			System.out.println(lst1);


		

		
	
		Project1 proObj=new Project1("Rahul", "Created", lst,lst1);
		ObjectMapper objM=new ObjectMapper();
		objM.writeValue(new File("./Complex.json"),proObj);
		System.out.println("=======End========");


	}
// TODO Auto-generated method stub

	

}
