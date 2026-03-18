package test.java.com.api.utilities;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

/**
 * Generic API Client for making HTTP requests
 */
public class APIClient {
    private static final Logger logger = LoggerFactory.getLogger(APIClient.class);

    /**
     * Perform GET request
     */
    public static Response get(RequestSpecification spec, String endpoint) {
        logger.info("Making GET request to: " + endpoint);
        Response response = given()
                .spec(spec)
                .when()
                .get(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform GET request with path parameters
     */
    public static Response get(RequestSpecification spec, String endpoint, Object... pathParams) {
        logger.info("Making GET request to: " + endpoint + " with path params");
        Response response = given()
                .spec(spec)
                .pathParams(pathParams)
                .when()
                .get(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform POST request
     */
    public static Response post(RequestSpecification spec, String endpoint, Object body) {
        logger.info("Making POST request to: " + endpoint);
        logger.debug("Request Body: " + body.toString());
        Response response = given()
                .spec(spec)
                .body(body)
                .when()
                .post(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform POST request without body
     */
    public static Response post(RequestSpecification spec, String endpoint) {
        logger.info("Making POST request to: " + endpoint);
        Response response = given()
                .spec(spec)
                .when()
                .post(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform PUT request
     */
    public static Response put(RequestSpecification spec, String endpoint, Object body) {
        logger.info("Making PUT request to: " + endpoint);
        logger.debug("Request Body: " + body.toString());
        Response response = given()
                .spec(spec)
                .body(body)
                .when()
                .put(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform PATCH request
     */
    public static Response patch(RequestSpecification spec, String endpoint, Object body) {
        logger.info("Making PATCH request to: " + endpoint);
        logger.debug("Request Body: " + body.toString());
        Response response = given()
                .spec(spec)
                .body(body)
                .when()
                .patch(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform DELETE request
     */
    public static Response delete(RequestSpecification spec, String endpoint) {
        logger.info("Making DELETE request to: " + endpoint);
        Response response = given()
                .spec(spec)
                .when()
                .delete(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform DELETE request with body
     */
    public static Response delete(RequestSpecification spec, String endpoint, Object body) {
        logger.info("Making DELETE request to: " + endpoint);
        logger.debug("Request Body: " + body.toString());
        Response response = given()
                .spec(spec)
                .body(body)
                .when()
                .delete(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }

    /**
     * Perform HEAD request
     */
    public static Response head(RequestSpecification spec, String endpoint) {
        logger.info("Making HEAD request to: " + endpoint);
        Response response = given()
                .spec(spec)
                .when()
                .head(endpoint);
        
        logger.info("Response Status Code: " + response.getStatusCode());
        return response;
    }
}
