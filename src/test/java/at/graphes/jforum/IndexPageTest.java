package at.graphes.jforum;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;

@QuarkusTest
public class IndexPageTest {

    @Test
    public void testIndexPage() {
        given()
          .when().get("/")
          .then()
             .statusCode(200)
             .body(containsString("JForum"))
             .body(containsString("Log in"))
             .body(containsString("Register"));
    }
}
