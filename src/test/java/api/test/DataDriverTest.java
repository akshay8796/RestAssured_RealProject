package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.User_endPoint;
import api.payload.User;
import api.utilities.DaataProvider;
import io.restassured.response.Response;

public class DataDriverTest 
{

	@Test(priority = 1,dataProvider ="Data",dataProviderClass = DaataProvider.class )
	 public void test_post_user(String userid,String username,String fname,String lname,String userEmail,String pwd,String ph)
	 {
		 User userpayload = new User();

		    userpayload.setId(Integer.parseInt(userid));
		    userpayload.setUsername(username);
		    userpayload.setFirstName(fname);
		    userpayload.setLastName(lname);
		    userpayload.setEmail(userEmail);
		    userpayload.setPassword(pwd);
		    userpayload.setPhone(ph);
		    Response response = User_endPoint.createUser(userpayload);
			
			 Assert.assertEquals(response.getStatusCode(), 200);
	 
	 }
	@Test(priority = 2,dataProvider = "UserNames",dataProviderClass = DaataProvider.class )
	public void testDeleteUserbyName(String username)
	{
		Response response = User_endPoint.Delete_User(username);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	 
}
