package api.test;

import java.util.logging.LogManager;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.User_endPoint;
import api.payload.User;
import io.restassured.response.Response;
import net.datafaker.Faker;

public class User_Test 
{
 Faker faker;
 User userpayload;	
 Logger logger = org.apache.logging.log4j.LogManager.getLogger(this.getClass());
 @BeforeClass
	public void StepData()
	{
		faker =new Faker();
		
		userpayload=new User();
		logger.info("Generated user test data: " + userpayload.getUsername());
		userpayload.setId(faker.idNumber().hashCode());            // Random ID
		userpayload.setUsername(faker.name().username());          // Random username
		userpayload.setFirstName(faker.name().firstName());        // Random first name
		userpayload.setLastName(faker.name().lastName());          // Random last name
		userpayload.setEmail(faker.internet().safeEmailAddress());    // Random email
		userpayload.setPassword(faker.internet().password());     // Random password
		userpayload.setPhone(faker.phoneNumber().cellPhone());  // Random phone number
		 
	
	}
 
 @Test(priority = 1)
 public void test_post_user()
 {
	 logger.info("============User is created===========");
	 Response response = User_endPoint.createUser(userpayload);
	 response.then().log().all();
	 Assert.assertEquals(response.getStatusCode(), 200);
	
 }

 @Test(priority = 2)
 public void test_GetUserByName()
 {  
	 logger.info("============Reading user inf===========");
	 Response response = User_endPoint.Get_User(this.userpayload.getUsername());
	 response.then().log().all();
	 Assert.assertEquals(response.getStatusCode(), 200);
	 
 }
 
 @Test(priority = 3)
 public void Test_UpdateUserbyname()
 {  logger.info("============Updating user ===========");
	 //update data using payload  // her we directly past the code when this test method run,it will generate again or update new data 
	    userpayload.setFirstName(faker.name().firstName());        // Random first name
		userpayload.setLastName(faker.name().lastName());          // Random last name
		userpayload.setEmail(faker.internet().safeEmailAddress());    // Random email
	 
	 Response response = User_endPoint.Update_User(this.userpayload.getUsername(),userpayload);
	 response.then().log().body();
	 Assert.assertEquals(response.getStatusCode(), 200);
	 
	 //checking data after update
	 Response responseAfterUpdate = User_endPoint.Get_User(this.userpayload.getUsername());
	
	 Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	  
 }
 @Test(priority = 4)
 public void testDeleteUserByName()
 {   logger.info("============Deleting user===========");
	Response response = User_endPoint.Delete_User(this.userpayload.getUsername()) ;
      Assert.assertEquals(response.getStatusCode(), 200);
     
 }
	
}
