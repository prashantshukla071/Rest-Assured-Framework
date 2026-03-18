package test.java.com.api.utilities;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

/**
 * Utility class for validating API responses
 */
public class ResponseValidation {
    private static final Logger logger = LoggerFactory.getLogger(ResponseValidation.class);

    /**
     * Assert response status code
     */
    public static void assertStatusCode(Response response, int expectedStatusCode) {
        logger.info("Asserting Status Code: " + expectedStatusCode);
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
                "Status code mismatch. Expected: " + expectedStatusCode + ", Actual: " + response.getStatusCode());
    }

    /**
     * Assert response body contains specific text
     */
    public static void assertResponseBodyContains(Response response, String expectedText) {
        logger.info("Asserting response body contains: " + expectedText);
        Assert.assertTrue(response.getBody().asString().contains(expectedText),
                "Response body does not contain: " + expectedText);
    }

    /**
     * Assert response body does not contain specific text
     */
    public static void assertResponseBodyNotContains(Response response, String unexpectedText) {
        logger.info("Asserting response body does not contain: " + unexpectedText);
        Assert.assertFalse(response.getBody().asString().contains(unexpectedText),
                "Response body contains unexpected text: " + unexpectedText);
    }

    /**
     * Assert specific response header exists
     */
    public static void assertHeaderExists(Response response, String headerName) {
        logger.info("Asserting header exists: " + headerName);
        Assert.assertNotNull(response.getHeader(headerName),
                "Header '" + headerName + "' not found in response");
    }

    /**
     * Assert specific response header value
     */
    public static void assertHeaderValue(Response response, String headerName, String expectedValue) {
        logger.info("Asserting header " + headerName + " equals: " + expectedValue);
        Assert.assertEquals(response.getHeader(headerName), expectedValue,
                "Header '" + headerName + "' value mismatch");
    }

    /**
     * Assert response is JSON
     */
    public static void assertResponseIsJSON(Response response) {
        logger.info("Asserting response is valid JSON");
        try {
            response.getBody().asString();
            Assert.assertTrue(response.getContentType().contains("application/json"),
                    "Response is not JSON");
        } catch (Exception e) {
            Assert.fail("Response is not valid JSON: " + e.getMessage());
        }
    }

    /**
     * Assert response time is within limit
     */
    public static void assertResponseTime(Response response, long maxTimeInMs) {
        logger.info("Asserting response time is less than: " + maxTimeInMs + "ms");
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime <= maxTimeInMs,
                "Response time exceeded limit. Expected: <= " + maxTimeInMs + "ms, Actual: " + responseTime + "ms");
    }

    /**
     * Assert JSON path value
     */
    public static void assertJsonPath(Response response, String jsonPath, Object expectedValue) {
        logger.info("Asserting JSON path '" + jsonPath + "' equals: " + expectedValue);
        Assert.assertEquals(response.jsonPath().get(jsonPath), expectedValue,
                "JSON path '" + jsonPath + "' value mismatch");
    }

    /**
     * Assert JSON path exists
     */
    public static void assertJsonPathExists(Response response, String jsonPath) {
        logger.info("Asserting JSON path exists: " + jsonPath);
        Assert.assertNotNull(response.jsonPath().get(jsonPath),
                "JSON path '" + jsonPath + "' not found");
    }

    /**
     * Assert response matches JSON schema from classpath
     */
    public static void assertJsonSchema(Response response, String schemaFileName) {
        logger.info("Asserting response matches JSON schema: " + schemaFileName);
        response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaFileName));
    }

    /**
     * Get JSON path value
     */
    public static Object getJsonPathValue(Response response, String jsonPath) {
        logger.info("Retrieving JSON path value: " + jsonPath);
        return response.jsonPath().get(jsonPath);
    }

    /**
     * Log response details
     */
    public static void logResponseDetails(Response response) {
        logger.info("=== Response Details ===");
        logger.info("Status Code: " + response.getStatusCode());
        logger.info("Content Type: " + response.getContentType());
        logger.info("Response Time: " + response.getTime() + "ms");
        logger.info("Response Body: \n" + response.prettyPrint());
        logger.info("========================");
    }
}
