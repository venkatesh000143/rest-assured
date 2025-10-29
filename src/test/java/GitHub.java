import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.HashMap;

import org.json.simple.JSONObject;
import io.restassured.http.ContentType;
public class GitHub {
@Test
public void getGitHub() {
		given().contentType(ContentType.JSON).auth().oauth2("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")
		.when().get("https://api.github.com/repos/OWNER/REPO")
		.then().log().all();
	}

public void postGitHub() {
	given().contentType(ContentType.JSON).auth().oauth2("")
	.when().post("https://api.github.com/user/repos")
	.then();
}
}
