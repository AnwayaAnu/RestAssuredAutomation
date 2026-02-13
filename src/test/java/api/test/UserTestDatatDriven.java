package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoint.UserEndpoint;
import api.payload.User;
import api.utilities.DataProviderUtility;
import io.restassured.response.Response;

public class UserTestDatatDriven
{
	User payload;
	@Test(priority=1, dataProvider="UserData", dataProviderClass=DataProviderUtility.class)
	public void createUserTest(String uid, String username, String fname, String lname, String email, String pw, String phone)
	{
		payload = new User();
		payload.setId(Integer.parseInt(uid));
		payload.setUsername(username);
		payload.setFirstname(fname);
		payload.setLastname(lname);
		payload.setEmail(email);
		payload.setPassword(pw);
		payload.setPhone(phone);
		
		Response response = UserEndpoint.createUser(payload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=2, dataProvider="userName", dataProviderClass=DataProviderUtility.class)
	public void deleteUser(String uname)
	{
		Response response = UserEndpoint.deleteUser(uname);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
