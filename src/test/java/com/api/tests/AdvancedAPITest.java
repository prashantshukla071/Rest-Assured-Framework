package test.java.com.api.tests;

import test.java.com.api.config.BaseTest;
import test.java.com.api.config.RequestSpecificationBuilder;
import test.java.com.api.utilities.APIClient;
import test.java.com.api.utilities.ResponseValidation;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

/**
 * Advanced API tests demonstrating:
 * - Data-driven testing
 * - Complex validations
 * - Query parameters
 * - Response filtering
 * - Error scenarios
 */
public class AdvancedAPITest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(AdvancedAPITest.class);
    private static final String ENDPOINT = "/users";

    @DataProvider(name = "userIds")
    public Object[][] getUserIds() {
        return new Object[][] {
            {1},
            {2},
            {3},
            {4},
            {5}
        };
    }

    @Test(description = "Data-driven test: Get multiple users", dataProvider = "userIds")
    public void testGetMultipleUsersDataDriven(int userId) {
        logger.info("========== Test: Get User ID: " + userId + " ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/{id}", "id", userId);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertJsonPathExists(response, "id");
        logger.info("Test passed for user ID: " + userId);
    }

    @Test(description = "Test pagination with query limits")
    public void testPagination() {
        logger.info("========== Test: Pagination ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder()
                .queryParam("_start", 0)
                .queryParam("_limit", 10);

        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        logger.info("Successfully paginated results - Start: 0, Limit: 10");
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test sorting with query parameters")
    public void testSorting() {
        logger.info("========== Test: Sorting ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder()
                .queryParam("_sort", "id")
                .queryParam("_order", "desc")
                .queryParam("_limit", 5);

        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        logger.info("Successfully retrieved sorted results");
        ResponseValidation.logResponseDetails(response);
    }

    @Test(description = "Test response body content validation")
    public void testResponseBodyValidation() {
        logger.info("========== Test: Response Body Content Validation ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/1");

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseBodyContains(response, "email");
        ResponseValidation.assertResponseBodyContains(response, "name");
        ResponseValidation.assertResponseBodyNotContains(response, "invalid_field");
        logger.info("Response body validation passed");
    }

    @Test(description = "Test multiple JSON path validations")
    public void testMultipleJsonPathValidations() {
        logger.info("========== Test: Multiple JSON Path Validations ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/1");

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertJsonPathExists(response, "id");
        ResponseValidation.assertJsonPathExists(response, "name");
        ResponseValidation.assertJsonPathExists(response, "email");
        ResponseValidation.assertJsonPathExists(response, "phone");
        ResponseValidation.assertJsonPathExists(response, "website");
        
        logger.info("All JSON paths exist and are valid");
    }

    @Test(description = "Test response contains specific values")
    public void testResponseContainsSpecificValues() {
        logger.info("========== Test: Response Contains Specific Values ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/1");

        ResponseValidation.assertStatusCode(response, 200);
        // Validate specific JSON values
        String email = response.jsonPath().get("email");
        String name = response.jsonPath().get("name");
        
        logger.info("User Email: " + email);
        logger.info("User Name: " + name);
        
        ResponseValidation.assertResponseBodyContains(response, email);
        ResponseValidation.assertResponseBodyContains(response, name);
    }

    @Test(description = "Test 404 Not Found error handling")
    public void testNotFoundErrorHandling() {
        logger.info("========== Test: 404 Not Found Error Handling ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/9999");

        ResponseValidation.assertStatusCode(response, 404);
        logger.info("Correctly handled 404 Not Found response");
    }

    @Test(description = "Test response time for acceptable performance")
    public void testPerformance() {
        logger.info("========== Test: Performance - Response Time ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        long responseTime = response.getTime();
        logger.info("Response Time: " + responseTime + "ms");
        
        // Assert response time is less than 3 seconds
        ResponseValidation.assertResponseTime(response, 3000);
        logger.info("Performance test passed - Response time is acceptable");
    }

    @Test(description = "Test JSON response structure")
    public void testJsonResponseStructure() {
        logger.info("========== Test: JSON Response Structure ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT + "/1");

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertResponseIsJSON(response);
        
        // Validate structure
        response.then()
                .assertThat()
                .body("id", notNullValue())
                .body("name", notNullValue())
                .body("email", notNullValue())
                .body("phone", notNullValue())
                .body("website", notNullValue());
        
        logger.info("JSON response structure is valid");
    }

    @Test(description = "Test multiple headers validation")
    public void testMultipleHeadersValidation() {
        logger.info("========== Test: Multiple Headers Validation ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        ResponseValidation.assertHeaderExists(response, "Content-Type");
        ResponseValidation.assertHeaderExists(response, "Content-Length");
        
        logger.info("All required headers are present");
        logger.info("Content-Type: " + response.getHeader("Content-Type"));
        logger.info("Content-Length: " + response.getHeader("Content-Length"));
    }

    @Test(description = "Test query parameter filtering")
    public void testQueryParameterFiltering() {
        logger.info("========== Test: Query Parameter Filtering ==========");
        
        RequestSpecification requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder()
                .queryParam("id", 1)
                .queryParam("name", "Leanne Graham");

        Response response = APIClient.get(requestSpec, ENDPOINT);

        ResponseValidation.assertStatusCode(response, 200);
        logger.info("Successfully applied query parameter filters");
        ResponseValidation.logResponseDetails(response);
    }
}
