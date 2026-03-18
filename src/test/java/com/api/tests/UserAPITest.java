package test.java.com.api.tests;

import test.java.com.api.config.BaseTest;
import test.java.com.api.config.RequestSpecificationBuilder;
import test.java.com.api.models.User;
import test.java.com.api.utilities.APIClient;
import test.java.com.api.utilities.JSONUtility;
import test.java.com.api.utilities.ResponseValidation;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

/**
 * Sample API tests using REST Assured framework
 * These tests demonstrate basic CRUD operations
 */
public class UserAPITest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(UserAPITest.class);
    private static final String ENDPOINT = "/users";
    private int createdUserId;

    @Test(description = "Test GET all users", priority = 1)
    public void testGetAllUsers() {
        logger.info("========== Test: Get All Users ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseIsJSON(response);
        logger.info("Successfully retrieved all users");
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test GET user by ID", priority = 2)
    public void testGetUserById() {
        logger.info("========== Test: Get User By ID ==========");
        
        int userId = 1;
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/{id}", "id", userId);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseIsJSON(response);
        ResponseValidation.assertJsonPathExists(response, "id");
        ResponseValidation.assertJsonPath(response, "id", userId);
        logger.info("Successfully retrieved user with ID: " + userId);
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test CREATE new user", priority = 3)
    public void testCreateUser() {
        logger.info("========== Test: Create New User ==========");
        
        User newUser = new User("John Doe", "john@example.com", "+1234567890");
        String userJson = JSONUtility.toJsonString(newUser);
        logger.debug("Creating user with data: " + userJson);

        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.post(requestSpec, ENDPOINT, userJson);

        ResponseValidation.assertStatusCode(response, 201);
        ResponseValidation.assertResponseIsJSON(response);
        ResponseValidation.assertJsonPathExists(response, "id");
        
        createdUserId = (Integer) ResponseValidation.getJsonPathValue(response, "id");
        logger.info("Successfully created user with ID: " + createdUserId);
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test UPDATE user", priority = 4, dependsOnMethods = "testCreateUser")
    public void testUpdateUser() {
        logger.info("========== Test: Update User ==========");
        
        User updatedUser = new User("Jane Doe", "jane@example.com", "+9876543210");
        String userJson = JSONUtility.toJsonString(updatedUser);
        logger.debug("Updating user with ID: " + createdUserId);

        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.put(requestSpec, ENDPOINT + "/{id}", userJson, "id", createdUserId);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseIsJSON(response);
        logger.info("Successfully updated user with ID: " + createdUserId);
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test DELETE user", priority = 5, dependsOnMethods = "testUpdateUser")
    public void testDeleteUser() {
        logger.info("========== Test: Delete User ==========");
        logger.debug("Deleting user with ID: " + createdUserId);

        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.delete(requestSpec, ENDPOINT + "/{id}", "id", createdUserId);

        ResponseValidation.assertStatusCode(response, 200);
        logger.info("Successfully deleted user with ID: " + createdUserId);
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test GET with query parameters", priority = 6)
    public void testGetUsersWithQueryParams() {
        logger.info("========== Test: Get Users With Query Params ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder()
                .queryParam("_limit", 5)
                .queryParam("_sort", "id")
                .queryParam("_order", "asc");

        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseIsJSON(response);
        logger.info("Successfully retrieved users with query parameters");
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test response time validation", priority = 7)
    public void testResponseTime() {
        logger.info("========== Test: Response Time Validation ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseTime(response, 5000); // 5 seconds
        logger.info("Response time is within acceptable limit");
    }

    @Test(description = "Test response headers validation", priority = 8)
    public void testResponseHeaders() {
        logger.info("========== Test: Response Headers Validation ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertHeaderExists(response, "Content-Type");
        ResponseValidation.assertHeaderValue(response, "Content-Type", "application/json; charset=utf-8");
        logger.info("Response headers are valid");
        ResponseValidation.logResponseDetails(response);
    }
}
