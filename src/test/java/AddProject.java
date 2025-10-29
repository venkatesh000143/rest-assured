import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.HashMap;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
//import io.restassured.response.Response;

 class AddProject {
@Test
public void add() {
	JSONObject j = new JSONObject();
	j.put("createdBy", "venkat01");
	j.put("projectName", "abcd40");
	j.put("status", "Created");
	j.put("teamSize", 0);
	given().body(j).contentType(ContentType.JSON)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().log().all();
}
@Test
public void Hashadd() {
	 HashMap h=new HashMap(); 
	 h.put("createdBy","venkat051"); 
	 h.put("projectName", "abcd439"); 
	 h.put("status", "Created");
	 h.put("teamSize", "0"); 
	 given().body(h).contentType(ContentType.JSON)
	 .when().post("http://49.249.28.218:8091/addProject") 
	 .then().log().all().assertThat().statusCode(201) ;
}
@Test
public void fileAdd() {
		File f=new File("./src/test/resources/file1.txt"); 
		given().body(f).contentType(ContentType.JSON)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		}
@Test
public void pojoAdd() {
	ProjectPOJO p=new ProjectPOJO("venkat072","project092","Created",0); 
	given().body(p).contentType(ContentType.JSON)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().log().all().assertThat().statusCode(201);
}
}
