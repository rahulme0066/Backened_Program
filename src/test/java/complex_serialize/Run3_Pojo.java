package complex_serialize;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project {
	private String projectName;
	private String projectStatus;
	List<String> teamMember;
	private ProjectManager pmObj;
public Project(){
		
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
	public ProjectManager getPmObj() {
		return pmObj;
	}
	public void setPmObj(ProjectManager pmObj) {
		this.pmObj = pmObj;
	}
	
	public Project(String projectName, String projectStatus, List<String> teamMember, ProjectManager pmObj) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamMember = teamMember;
		this.pmObj = pmObj;
	}

}
 class ProjectManager {
	private String name;
	private String id;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public ProjectManager(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}
	
}


public class Run3_Pojo {

	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		List<String> lst=new ArrayList<String>();
		lst.add("john");
		lst.add("devid");
		lst.add("Steva");
		ProjectManager pm=new ProjectManager("Sagar", "tp01");
//		ProjectManager pm1=new ProjectManager("Sagar02", "tp03");
//		List<Object> lst1=new ArrayList<Object>();
//		lst1.add(pm);
//		lst1.add(pm1);

		
	
		Project proObj=new Project("Rahul", "Created", lst,pm);
		ObjectMapper objM=new ObjectMapper();
		objM.writeValue(new File("./Complex.json"),proObj);
		System.out.println("=======End========");


	}

}
