# REST Assured API Testing Framework

A comprehensive, production-ready testing framework for REST API testing using REST Assured library with TestNG, Gson, and extensive reporting capabilities.

## Table of Contents
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Important Notes](#important-notes)
- [Troubleshooting](#troubleshooting)
- [Best Practices](#best-practices)

## Features

- **REST Assured Integration**: Easy HTTP request handling (GET, POST, PUT, PATCH, DELETE, HEAD)
- **TestNG Framework**: Powerful test management with parallel execution support
- **Configuration Management**: Centralized config properties for easy environment switching
- **Response Validation**: Built-in utilities for validating status codes, headers, response body, and JSON paths
- **JSON Support**: Automatic JSON serialization/deserialization with Gson
- **Logging**: Comprehensive logging with Logback framework
- **Reporting**: Support for Allure and ExtentReports
- **Authentication**: Built-in support for Bearer Token and Basic Authentication
- **Request Specifications**: Reusable request specifications for different scenarios
- **Data-Driven Testing**: Support for parameterized tests with TestNG DataProviders

## Project Structure

```
rest-assured-framework/
├── pom.xml                                 # Maven configuration
├── README.md                               # This file
├── .gitignore                              # Git ignore configuration
├── .github/
│   └── copilot-instructions.md             # AI Assistant guidelines
├── src/
│   └── test/
│       ├── java/
│       │   └── com/api/
│       │       ├── config/                 # Configuration classes
│       │       │   ├── BaseTest.java       # Base test class with setup/teardown
│       │       │   ├── ConfigProperties.java  # Config properties loader
│       │       │   └── RequestSpecificationBuilder.java  # Request spec builder
│       │       ├── models/                 # Data models
│       │       │   └── User.java           # User model for JSON serialization
│       │       ├── tests/                  # Test classes
│       │       │   ├── UserAPITest.java    # User API tests
│       │       │   └── AdvancedAPITest.java # Advanced API tests
│       │       └── utilities/              # Utility classes
│       │           ├── APIClient.java      # Generic HTTP client
│       │           ├── ResponseValidation.java  # Response assertion utilities
│       │           └── JSONUtility.java    # JSON parsing utilities
│       └── resources/
│           ├── config.properties           # Configuration properties
│           ├── testng.xml                  # TestNG test suite configuration
│           └── logback.xml                 # Logging configuration
├── target/                                 # Maven build output (generated)
└── logs/                                   # Test execution logs (generated)
```

## Prerequisites

- **Java**: JDK 11 or higher
  - Verify: `java -version`
- **Maven**: 3.6.0 or higher
  - Verify: `mvn -version`
- **Git**: For version control (optional)

- **Git**: For version control (optional)

## Dependencies

- **REST Assured**: 5.3.2 - REST API testing library
- **TestNG**: 7.8.1 - Test framework
- **Gson**: 2.10.1 - JSON serialization/deserialization
- **SLF4J**: 2.0.7 - Logging facade
- **Logback**: 1.4.11 - Logging implementation
- **Allure**: 2.21.0 - Test reporting
- **ExtentReports**: 5.0.9 - Test reporting

## Installation & Setup

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd rest-assured-framework
```

### Step 2: Install Maven Dependencies
```bash
mvn clean install
```
This downloads all required dependencies and builds the project.

### Step 3: Configure API Endpoint
Edit `src/test/resources/config.properties`:
```properties
# Base URI for your API
base_uri=https://jsonplaceholder.typicode.com

# Base path for all endpoints (leave empty if not needed)
base_path=

# Port (typically 80 for HTTP, 443 for HTTPS)
port=443

# Request timeout in milliseconds
request_timeout=5000

# Environment
environment=test
```

### Step 4: Verify Installation
```bash
mvn clean compile
```

## Configuration

### config.properties
Located at `src/test/resources/config.properties`

| Property | Description | Example |
|----------|-------------|---------|
| `base_uri` | API endpoint URL | `https://api.example.com` |
| `base_path` | Base path for endpoints | `/api/v1` |
| `port` | Port number | `443` |
| `request_timeout` | Timeout in milliseconds | `5000` |
| `environment` | Target environment | `test`, `staging`, `prod` |
| `api_key` | API key if required | `your-api-key` |

### TestNG Configuration
Located at `src/test/resources/testng.xml`

Modify for parallel execution:
```xml
<suite name="REST Assured API Test Suite" parallel="methods" thread-count="5">
```

## Running Tests

### Option 1: Run All Tests
```bash
mvn clean test
```

### Option 2: Run Specific Test Class
```bash
mvn clean test -Dtest=UserAPITest
```

### Option 3: Run Specific Test Method
```bash
mvn clean test -Dtest=UserAPITest#testGetAllUsers
```

### Option 4: Run Tests with Specific Group
```bash
mvn clean test -Dgroups=sanity
```

### Option 5: Run Tests in Parallel
Edit `testng.xml` and set `thread-count`:
```bash
mvn clean test
```

### Option 6: Skip Tests During Build
```bash
mvn clean install -DskipTests
```

### Option 7: Run Tests with Verbose Output
```bash
mvn clean test -X
```

## Viewing Test Reports

### Allure Reports
```bash
# Generate Allure report
mvn allure:report

# Open in browser
mvn allure:serve
```

### TestNG Reports
Located in: `target/surefire-reports/`

## Framework Architecture

### 1. **BaseTest.java**
- Base class for all tests
- Initializes REST Assured configuration
- Sets up request specifications
- Handles setup/teardown logic

### 2. **ConfigProperties.java**
- Loads `config.properties` file
- Provides centralized access to configuration
- Usage: `ConfigProperties.getBaseUri()`

### 3. **RequestSpecificationBuilder.java**
- Creates reusable request specifications
- Supports JSON, XML, and form data
- Handles authentication (Bearer, Basic Auth)

### 4. **APIClient.java**
- Generic HTTP client for all request types
- Methods: `get()`, `post()`, `put()`, `patch()`, `delete()`
- Automatic logging of requests/responses

### 5. **ResponseValidation.java**
- Validates response status codes, headers, and body
- JSON path assertions
- Response time validations

### 6. **JSONUtility.java**
- JSON serialization/deserialization
- Pretty printing
- POJO to JSON conversion

### 7. **User.java**
- Sample data model
- Demonstrates POJO mapping with Gson annotations

## Writing Your First Test

### Example: Simple API Test
```java
@Test(description = "Get all users from API")
public void testGetAllUsers() {
    // Get default request specification
    RequestSpecification spec = RequestSpecificationBuilder.getRequestSpecBuilder();
    
    // Make GET request
    Response response = APIClient.get(spec, "/users");
    
    // Validate response
    ResponseValidation.assertStatusCode(response, 200);
}
```

### Example: POST Request with Assertion
```java
@Test(description = "Create a new user")
public void testCreateUser() {
    // Create user object
    User user = new User("John Doe", "john@example.com", "555-1234");
    
    // Get request specification
    RequestSpecification spec = RequestSpecificationBuilder.getRequestSpecBuilder();
    
    // Convert to JSON and POST
    String userJson = JSONUtility.toJsonString(user);
    Response response = APIClient.post(spec, "/users", userJson);
    
    // Assertions
    ResponseValidation.assertStatusCode(response, 201);
    ResponseValidation.assertResponseIsJSON(response);
}
```

## Important Notes

### ⚠️ Package Structure
All Java classes are in the `test.java.com.api.*` package structure (not just `com.api.*`). This matches the Maven directory layout:
- Package: `test.java.com.api.tests`
- Physical location: `src/test/java/com/api/tests`

### ✅ Best Practices
1. **Always extend BaseTest** - Ensures proper initialization
2. **Use ConfigProperties** - Never hardcode URLs or ports
3. **Add meaningful test names** - Use `@Test(description = "...")`
4. **Log important steps** - Use SLF4J logger
5. **Reuse RequestSpecifications** - Build once, use multiple times
6. **Validate thoroughly** - Check status codes and response body
7. **Handle errors gracefully** - Use try-catch for error scenarios
8. **Keep tests independent** - Don't create dependencies between tests

## Logging

### Log Configuration
Located at `src/test/resources/logback.xml`

### Log Output Levels
- **DEBUG**: Detailed diagnostic information
- **INFO**: High-level lifecycle events
- **WARN**: Warnings for potential issues
- **ERROR**: Error conditions

### Log Locations
- console: Real-time output
- `logs/api_tests.log`: All logs
- `logs/api_tests_error.log`: Error logs only

## Troubleshooting

### Problem: "Failed to read config.properties"
**Solution**: 
```bash
mvn clean compile
# Ensure file exists at src/test/resources/config.properties
```

### Problem: Import errors in IDE
**Solution**:
```bash
mvn clean install
# Right-click project → Maven → Update Project
```

### Problem: Tests fail with SSL errors
**Solution**: Add to config.properties:
```properties
# (Development/Testing only - NOT recommended for production)
rest.assured.ssl.verification=false
```

### Problem: Connection timeout
**Solution**: Increase timeout in config.properties:
```properties
request_timeout=10000  # 10 seconds
```

### Problem: Port already in use
**Solution**: Change port in config.properties or kill the process using that port

## CI/CD Integration

### GitHub Actions
```yaml
name: API Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '11'
      - run: mvn clean test
```

### Jenkins
```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test'
            }
        }
    }
}
```

## Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit changes: `git commit -am 'Add your feature'`
4. Push to branch: `git push origin feature/your-feature`
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support & Questions

For issues or questions:
1. Check the **Troubleshooting** section above
2. Review existing test examples in the `/src/test/java` directory
3. Check test execution logs in `/logs` directory
4. Refer to [REST Assured Documentation](https://rest-assured.io/)
- Contact the development team

## Version History

- **1.0.0** (2026-03-19): Initial release with core framework setup
  - REST Assured integration
  - TestNG framework
  - Configuration management
  - Response validation utilities
  - Logging setup
  - Sample test classes

---

**Framework Version**: 1.0.0  
**Last Updated**: March 19, 2026  
**Java Version**: 11+  
**Maven Version**: 3.6.0+
