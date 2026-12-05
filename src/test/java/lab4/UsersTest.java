package lab4;

import org.junit.jupiter.api.Test;

import static lab4.ReqresApi.assertJson;
import static lab4.ReqresApi.jsonRequest;
import static lab4.ReqresApi.request;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.isEmptyString;

class UsersTest {
    @Test
    void listsSecondPageOfUsers() {
        assertJson(request().queryParam("page", 2).get("/users"), 200, ReqresApi.USER_LIST_SCHEMA)
                .body("page", equalTo(2))
                .body("data", hasSize(6));
    }

    @Test
    void returnsUserById() {
        assertJson(request().get("/users/2"), 200, ReqresApi.USER_SCHEMA)
                .body("data.id", equalTo(2));
    }

    @Test
    void returnsNotFoundForMissingUser() {
        assertJson(request().get("/users/23"), 404, ReqresApi.EMPTY_OBJECT_SCHEMA);
    }

    @Test
    void createsUser() {
        String body = """
                {"name":"Alex QA","job":"Student"}
                """;

        assertJson(jsonRequest(body).post("/users"), 201, ReqresApi.CREATED_USER_SCHEMA)
                .body("name", equalTo("Alex QA"))
                .body("job", equalTo("Student"));
    }

    @Test
    void updatesUserWithPut() {
        String body = """
                {"name":"Alex QA","job":"QA Engineer"}
                """;

        assertJson(jsonRequest(body).put("/users/2"), 200, ReqresApi.UPDATED_USER_SCHEMA)
                .body("name", equalTo("Alex QA"))
                .body("job", equalTo("QA Engineer"));
    }

    @Test
    void updatesOneUserFieldWithPatch() {
        String body = """
                {"job":"Senior QA Engineer"}
                """;

        assertJson(jsonRequest(body).patch("/users/2"), 200, ReqresApi.PATCHED_USER_SCHEMA)
                .body("job", equalTo("Senior QA Engineer"));
    }

    @Test
    void deletesUserAndReturnsNoBody() {
        request().delete("/users/2").then()
                .statusCode(204)
                .body(isEmptyString());
    }
}
