# REST Assured API Testing Framework - Setup Guide

## Quick Start

1. **Environment Setup**
   - Install Java 11+ and Maven 3.6.0+
   - Clone the repository
   - Run: `mvn clean install`

2. **Configuration**
   - Update `src/test/resources/config.properties` with your API endpoint
   - Run tests: `mvn clean test`

3. **Key Components**
   - `BaseTest` - Base class for all test classes
   - `ConfigProperties` - Centralized configuration management
   - `APIClient` - Generic HTTP client
   - `ResponseValidation` - Response validation utilities
   - `RequestSpecificationBuilder` - Request specification builder

## Test Execution

- All tests: `mvn clean test`
- Specific test: `mvn clean test -Dtest=UserAPITest`
- With reporting: `mvn clean test && mvn allure:report`

## Adding New Tests

1. Create test class extending `BaseTest`
2. Implement test methods with `@Test` annotation
3. Use `APIClient` for HTTP requests
4. Use `ResponseValidation` for assertions
5. Update `testng.xml` to include new test class

## Framework Structure

```
src/test/java/com/api/
├── config/       - Configuration & base setup
├── tests/        - Test classes
├── utilities/    - Helper & utility classes
└── models/       - Data models/POJOs

src/test/resources/
├── config.properties  - Configuration
├── testng.xml        - Test configuration
└── logback.xml       - Logging configuration
```

## Best Practices

- Always extend `BaseTest`
- Use configuration properties (never hardcode values)
- Validate both status code and response content
- Log important test steps
- Use data providers for data-driven tests
- Group related tests in one test class
- Use meaningful test names and descriptions