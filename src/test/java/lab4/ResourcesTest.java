package lab4;

import org.junit.jupiter.api.Test;

import static lab4.ReqresApi.assertJson;
import static lab4.ReqresApi.request;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

class ResourcesTest {
    @Test
    void listsResources() {
        assertJson(request().get("/unknown"), 200, ReqresApi.RESOURCE_LIST_SCHEMA)
                .body("page", equalTo(1))
                .body("data", hasSize(6));
    }

    @Test
    void returnsResourceById() {
        assertJson(request().get("/unknown/2"), 200, ReqresApi.RESOURCE_SCHEMA)
                .body("data.id", equalTo(2));
    }

    @Test
    void returnsNotFoundForMissingResource() {
        assertJson(request().get("/unknown/23"), 404, ReqresApi.EMPTY_OBJECT_SCHEMA);
    }
}
