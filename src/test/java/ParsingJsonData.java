import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
public class ParsingJsonData {
//@Test
public void Parsing1() {
	
	Response res = given().header("x-api-key","reqres-free-v1").queryParam("page", 2).pathParam("username", "users")
	.when().get("https://reqres.in/api/{username}");
	
	System.out.println(res.getStatusCode());
	Assert.assertEquals(res.getStatusCode(), 200);
	System.out.println(res.getHeader("Content-Type"));
	System.out.println(res.getTime()>=1000);
	String email = res.jsonPath().get("data[2].email").toString();
	System.out.println(email);
	
}
@Test
public void Parsing2() {
	Response res = given().header("x-api-key","reqres-free-v1").queryParam("page", 2).pathParam("username", "users")
			.when().get("https://reqres.in/api/{username}");
	//JSONObject res1 = new JSONObject(res.asString());

	
}
}
