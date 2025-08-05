package api.endpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//User_endPoint.java
//Create for perform Create ,Read,Update .Delete Requests to the "user" API

public class User_endPoint 
{
	//created for getting url from properties file
	static ResourceBundle getURL()
	{
     	ResourceBundle routes=ResourceBundle.getBundle("routes"); //load the properties file
	 return routes;
	}
	
	
 
	public static Response createUser(User payload)
	 {
		 String post_url = getURL().getString("postUrl");
	      Response res = given() 
		    .contentType(ContentType.JSON)
		    .accept(ContentType.JSON)
		    .body(payload)
		    .when()
		    .post(post_url);
	
	return res;
		
	 }
	
	public static Response Get_User(String username)
	 {
		
		String get_url = getURL().getString("getUrl");
	Response res = given() 
		  .pathParam("username", username)
		  
		 .when()
		    .get(get_url);
	
	return res;
		
	 }
	
	public static Response Update_User(String username,User payload)
	 {
		String Update_url = getURL().getString("updateUrl");
	Response res = given() 
		    .contentType(ContentType.JSON)
		    .accept(ContentType.JSON)
		    .pathParam("username", username)
		    .body(payload)
		 .when()
		    .put(Update_url);
	
	return res;
		
	 }
	
	public static Response Delete_User(String username)
	 {
		
		String Delete_url = getURL().getString("deleteUrl");
	Response res = given() 
		  .pathParam("username", username)
		  
		 .when()
		    .delete(Delete_url);
	
	return res;
		
	 }
	
	
	
	
}
