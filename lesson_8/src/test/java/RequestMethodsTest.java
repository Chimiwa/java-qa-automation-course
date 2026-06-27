import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
public class RequestMethodsTest extends BaseTest {
    @Test
    void getRequestTest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }
    @Test
    void postRawTextTest() {
        String body = """
                This is expected to be sent back as part of response body.
                """;
        given()
                .contentType(ContentType.TEXT)
                .body(body)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(body));
    }
    @Test
    void postFormDataTest() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .body("foo1=bar1&foo2=bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200);
    }
    @Test
    void putRequestTest() {
        String body = "This is expected to be sent back as part of response body.";
        given()

                .contentType(ContentType.TEXT)
                .body(body)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("data", equalTo(body));
    }
    @Test
    void patchRequestTest() {
        String body = "This is expected to be sent back as part of response body.";
        given()
                .contentType(ContentType.TEXT)
                .body(body)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("data", equalTo(body));
    }
    @Test
    void deleteRequestTest() {
        String body = "This is expected to be sent back as part of response body.";
        given()
                .contentType(ContentType.TEXT)
                .body(body)
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("data", equalTo(body));
    }
}