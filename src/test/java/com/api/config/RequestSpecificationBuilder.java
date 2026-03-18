package test.java.com.api.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Builder class for creating custom request specifications
 */
public class RequestSpecificationBuilder {

    /**
     * Get a default request specification
     */
    public static RequestSpecification getRequestSpecBuilder() {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setBaseUri(ConfigProperties.getBaseUri())
                .setBasePath(ConfigProperties.getBasePath())
                .setPort(ConfigProperties.getPort())
                .build();
    }

    /**
     * Get request specification with custom headers
     */
    public static RequestSpecification getRequestSpecBuilder(String headerKey, String headerValue) {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader(headerKey, headerValue)
                .setBaseUri(ConfigProperties.getBaseUri())
                .setBasePath(ConfigProperties.getBasePath())
                .setPort(ConfigProperties.getPort())
                .build();
    }

    /**
     * Get request specification with authentication bearer token
     */
    public static RequestSpecification getRequestSpecWithBearerToken(String token) {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .setBaseUri(ConfigProperties.getBaseUri())
                .setBasePath(ConfigProperties.getBasePath())
                .setPort(ConfigProperties.getPort())
                .build();
    }

    /**
     * Get request specification with basic authentication
     */
    public static RequestSpecification getRequestSpecWithBasicAuth(String username, String password) {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setAuth(RestAssured.basic(username, password))
                .setBaseUri(ConfigProperties.getBaseUri())
                .setBasePath(ConfigProperties.getBasePath())
                .setPort(ConfigProperties.getPort())
                .build();
    }

    /**
     * Get request specification for XML content
     */
    public static RequestSpecification getRequestSpecBuilderForXML() {
        return new RequestSpecBuilder()
                .setContentType(ContentType.XML)
                .setAccept(ContentType.XML)
                .setBaseUri(ConfigProperties.getBaseUri())
                .setBasePath(ConfigProperties.getBasePath())
                .setPort(ConfigProperties.getPort())
                .build();
    }
}
