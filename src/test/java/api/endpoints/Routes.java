package api.endpoints;

/*
  Base URL ="https://petstore.swagger.io/v2"
 * create user = "https://petstore.swagger.io/v2/user"
 * get user = "https://petstore.swagger.io/v2/user/{username}"
 * update user ="https://petstore.swagger.io/v2/user/{username}"
 * Delete user ="https://petstore.swagger.io/v2/user/{username}"
 */


public class Routes {
public static String BaseURL="https://petstore.swagger.io/v2";

//User module
	
public static String postUrl   = BaseURL + "/user";              // Create user (POST)
public static String getUrl    = BaseURL + "/user/{username}";   // Get user by username (GET)
public static String updateUrl = BaseURL + "/user/{username}";   // Update user by username (PUT)
public static String deleteUrl = BaseURL + "/user/{username}";   // Delete user by username (DELETE)

// store module
    // here you will create Store module URLS
    //Don't create separate class // use same class for the other module to


//pet module
   // here you will create pet module URLs
}
