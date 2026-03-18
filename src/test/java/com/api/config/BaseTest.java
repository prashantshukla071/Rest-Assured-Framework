package test.java.com.api.config;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base test class for all API tests
 * Handles initialization and teardown of REST Assured configuration
 */
public class BaseTest {
    protected static RequestSpecification requestSpec;
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite
    public void setUp() {
        logger.info("========== Test Suite Started ==========");
        logger.info("Initializing REST Assured configuration...");
        
        RestAssured.baseURI = ConfigProperties.getBaseUri();
        RestAssured.basePath = ConfigProperties.getBasePath();
        RestAssured.port = ConfigProperties.getPort();
        
        requestSpec = RequestSpecificationBuilder.getRequestSpecBuilder();
        
        logger.info("Base URI: " + RestAssured.baseURI);
        logger.info("Base Path: " + RestAssured.basePath);
        logger.info("REST Assured configuration completed");
    }

    @AfterSuite
    public void tearDown() {
        logger.info("========== Test Suite Ended ==========");
        logger.info("Cleaning up test resources...");
        RestAssured.reset();
        logger.info("Test resources cleaned up");
    }

    /**
     * Get a fresh request specification for each test
     */
    protected RequestSpecification getRequestSpec() {
        return RequestSpecificationBuilder.getRequestSpecBuilder();
    }
}
