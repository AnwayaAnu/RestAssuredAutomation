package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoint.UserEndpoint;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest 
{
	User payload;
	Faker fk;
	@BeforeClass
	public void setUp()
	{
		fk = new Faker();
		payload = new User();
		payload.setId(fk.idNumber().hashCode());
		payload.setUsername(fk.name().username());
		payload.setFirstname(fk.name().firstName());
		payload.setLastname((fk.name().lastName()));
		payload.setEmail(fk.internet().emailAddress());
		payload.setPassword(fk.internet().password());
		payload.setPhone(fk.phoneNumber().cellPhone());
		payload.setUserStatus(0);
						
	}
	
	@Test(priority=1)
	public void testPostUser()
	{
		Response response = UserEndpoint.createUser(payload);
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		response.then().log().all();
		
	}
	
	@Test(priority=2)
	public void testGetUser()
	{
		Response response = UserEndpoint.getUser(this.payload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=3)
	public void testUpdateUser()
	{
		payload.setFirstname(fk.name().firstName());
		payload.setLastname((fk.name().lastName()));
		payload.setEmail(fk.internet().emailAddress());
		
		Response response = UserEndpoint.updateUser(this.payload.getUsername(),payload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"))
	}
	
	@Test(priority=4)
	public void testDeleteUser()
	{
		Response response = UserEndpoint.deleteUser(this.payload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}
