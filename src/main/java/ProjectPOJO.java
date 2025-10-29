
public class ProjectPOJO {
	
private String createdBy;
private String projectName;
private String status;
private int teamSize;
public ProjectPOJO(String createdBy,String projectName,String status,int teamSize ) {
	this.createdBy=createdBy;
	this.projectName=projectName;
	this.status=status;
	this.teamSize=teamSize;
}
public ProjectPOJO() {
	
}
public String getCreatedBy() {
	return createdBy;
}
public void setcreatedBy(String createdBy) {
	this.createdBy=createdBy;
}
public String getprojectName() {
	return projectName;
}
public void setprojectName(String projectName) {
	this.projectName=projectName;
}
public String getstatus() {
	return status;
}
public void setstatus(String status) {
	this.status=status;
}
public int getteamSize() {
	return teamSize;
}
public void setteamSize(int teamSize) {
	this.teamSize=teamSize;
}
}


