package lab4;

import java.net.URI;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

final class ReqresApi {
    private ReqresApi() {
    }

    static RequestSpecification request() {
        RequestSpecification request = given()
                .baseUri("https://reqres.in")
                .basePath("/api")
                .accept(ContentType.JSON);

        String key = System.getenv("REQRES_API_KEY");
        if (key != null && !key.isBlank()) {
            request.header("x-api-key", key);
        }

        String proxyAddress = System.getProperty("reqres.proxy");
        if (proxyAddress != null) {
            URI proxy = URI.create(proxyAddress);
            request.proxy(proxy.getHost(), proxy.getPort());
        }

        return request;
    }

    static RequestSpecification jsonRequest(String body) {
        return request().contentType(ContentType.JSON).body(body);
    }

    static ValidatableResponse assertJson(Response response, int status, String schema) {
        return response.then()
                .statusCode(status)
                .contentType(ContentType.JSON)
                .body(matchesJsonSchema(schema));
    }

    static final String USER_LIST_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["page", "per_page", "total", "total_pages", "data"],
              "properties": {
                "page": {"type": "integer"},
                "per_page": {"type": "integer"},
                "total": {"type": "integer"},
                "total_pages": {"type": "integer"},
                "data": {
                  "type": "array",
                  "items": {
                    "type": "object",
                    "required": ["id", "email", "first_name", "last_name", "avatar"],
                    "properties": {
                      "id": {"type": "integer"},
                      "email": {"type": "string", "format": "email"},
                      "first_name": {"type": "string", "minLength": 1},
                      "last_name": {"type": "string", "minLength": 1},
                      "avatar": {"type": "string", "format": "uri"}
                    }
                  }
                }
              }
            }
            """;

    static final String USER_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["data"],
              "properties": {
                "data": {
                  "type": "object",
                  "required": ["id", "email", "first_name", "last_name", "avatar"],
                  "properties": {
                    "id": {"type": "integer"},
                    "email": {"type": "string", "format": "email"},
                    "first_name": {"type": "string", "minLength": 1},
                    "last_name": {"type": "string", "minLength": 1},
                    "avatar": {"type": "string", "format": "uri"}
                  }
                }
              }
            }
            """;

    static final String CREATED_USER_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["name", "job", "id", "createdAt"],
              "properties": {
                "name": {"type": "string", "minLength": 1},
                "job": {"type": "string", "minLength": 1},
                "id": {"type": "string", "minLength": 1},
                "createdAt": {"type": "string", "format": "date-time"}
              }
            }
            """;

    static final String UPDATED_USER_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["name", "job", "updatedAt"],
              "properties": {
                "name": {"type": "string", "minLength": 1},
                "job": {"type": "string", "minLength": 1},
                "updatedAt": {"type": "string", "format": "date-time"}
              }
            }
            """;

    static final String PATCHED_USER_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["job", "updatedAt"],
              "properties": {
                "job": {"type": "string", "minLength": 1},
                "updatedAt": {"type": "string", "format": "date-time"}
              }
            }
            """;

    static final String RESOURCE_LIST_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["page", "per_page", "total", "total_pages", "data"],
              "properties": {
                "page": {"type": "integer"},
                "per_page": {"type": "integer"},
                "total": {"type": "integer"},
                "total_pages": {"type": "integer"},
                "data": {
                  "type": "array",
                  "items": {
                    "type": "object",
                    "required": ["id", "name", "year", "color", "pantone_value"],
                    "properties": {
                      "id": {"type": "integer"},
                      "name": {"type": "string", "minLength": 1},
                      "year": {"type": "integer"},
                      "color": {"type": "string", "pattern": "^#[0-9a-fA-F]{6}$"},
                      "pantone_value": {"type": "string", "minLength": 1}
                    }
                  }
                }
              }
            }
            """;

    static final String RESOURCE_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["data"],
              "properties": {
                "data": {
                  "type": "object",
                  "required": ["id", "name", "year", "color", "pantone_value"],
                  "properties": {
                    "id": {"type": "integer"},
                    "name": {"type": "string", "minLength": 1},
                    "year": {"type": "integer"},
                    "color": {"type": "string", "pattern": "^#[0-9a-fA-F]{6}$"},
                    "pantone_value": {"type": "string", "minLength": 1}
                  }
                }
              }
            }
            """;

    static final String REGISTRATION_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["id", "token"],
              "properties": {
                "id": {"type": "integer"},
                "token": {"type": "string", "minLength": 1}
              }
            }
            """;

    static final String LOGIN_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["token"],
              "properties": {
                "token": {"type": "string", "minLength": 1}
              }
            }
            """;

    static final String ERROR_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "required": ["error"],
              "properties": {
                "error": {"type": "string", "minLength": 1}
              }
            }
            """;

    static final String EMPTY_OBJECT_SCHEMA = """
            {
              "$schema": "http://json-schema.org/draft-04/schema#",
              "type": "object",
              "maxProperties": 0
            }
            """;
}
