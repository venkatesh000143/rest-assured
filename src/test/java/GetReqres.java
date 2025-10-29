import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
public class GetReqres {
@Test
public void getUser() {
	given().header("x-api-key","reqres-free-v1")
	.when().get("https://reqres.in/api/users?page=2")
	.then().log().all();
}
@Test
public void PostUser() {
HashMap h=new HashMap();
h.put("name", "venkyy");
h.put("job", "SDET");
given().header("x-api-key","reqres-free-v1").body(h).contentType(ContentType.JSON)
.when().post("https://reqres.in/api/users")
.then().log().all();
}
@Test
public void putUser() {
	HashMap h=new HashMap();
	h.put("name", "venkyy");
	h.put("job", "SDET2");
	given().body(h).header("x-api-key","reqres-free-v1").contentType(ContentType.JSON)
	.when().put("https://reqres.in/api/users/2")
	.then().log().all().assertThat().statusCode(200);
}
@Test
public void deleteUser() {
	given().header("x-api-key","reqres-free-v1")
	.when().delete("https://reqres.in/api/users/2")
	.then().log().all().statusCode(204);
}
}
