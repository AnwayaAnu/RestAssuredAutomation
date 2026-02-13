package api.endpoint;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static  org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.response.Response;

public class UserEndpoint 
{
	public static Response createUser(User payload)
	{
		Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		.when()
		.post(Routes.postUrl);
		return response;
	}
	
	public static Response getUser(String username)
	{
		Response response = given()
		.pathParam("username", username)
		.when()
		.get(Routes.getUrl);
		return response;
	}
	
	
	public static Response updateUser(String username, User payload)
	{
		Response response = given()
				.contentType("application/json")
				.accept("application/json")
				.pathParam("username", username)
				.body(payload)
				.when()
				.put(Routes.putUrl);
				return response;
	}
	
	public static Response deleteUser(String username)
	{
		Response response = given()
				.pathParam("username", username)
				.when()
				.delete(Routes.deleteUrl);
				return response;
	}
	
	
}
