package lab4;

import org.junit.jupiter.api.Test;

import static lab4.ReqresApi.assertJson;
import static lab4.ReqresApi.jsonRequest;
import static org.hamcrest.Matchers.equalTo;

class AuthTest {
    @Test
    void registersDemoUser() {
        String body = """
                {"email":"eve.holt@reqres.in","password":"pistol"}
                """;

        assertJson(jsonRequest(body).post("/register"), 200, ReqresApi.REGISTRATION_SCHEMA)
                .body("id", equalTo(4));
    }

    @Test
    void rejectsRegistrationWithoutEmail() {
        String body = """
                {"password":"pistol"}
                """;

        assertJson(jsonRequest(body).post("/register"), 400, ReqresApi.ERROR_SCHEMA)
                .body("error", equalTo("Missing email or username"));
    }

    @Test
    void rejectsRegistrationWithoutPassword() {
        String body = """
                {"email":"eve.holt@reqres.in"}
                """;

        assertJson(jsonRequest(body).post("/register"), 400, ReqresApi.ERROR_SCHEMA)
                .body("error", equalTo("Missing password"));
    }

    @Test
    void logsInExistingDemoUser() {
        // Пользователь с id=4 присутствует на первой странице GET /api/users.
        String body = """
                {"email":"eve.holt@reqres.in","password":"test-password"}
                """;

        assertJson(jsonRequest(body).post("/login"), 200, ReqresApi.LOGIN_SCHEMA);
    }

    @Test
    void rejectsLoginWithoutPassword() {
        String body = """
                {"email":"eve.holt@reqres.in"}
                """;

        assertJson(jsonRequest(body).post("/login"), 400, ReqresApi.ERROR_SCHEMA)
                .body("error", equalTo("Missing password"));
    }

    @Test
    void rejectsLoginWithUnknownEmail() {
        String body = """
                {"email":"invalid@example.com","password":"test-password"}
                """;

        assertJson(jsonRequest(body).post("/login"), 400, ReqresApi.ERROR_SCHEMA)
                .body("error", equalTo("user not found"));
    }
}
