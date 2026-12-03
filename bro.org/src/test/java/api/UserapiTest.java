package api;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class UserapiTest {

    @Test
    public void getUserTest() {

        given()
            .header("Accept", "application/json")

        .when()
            .get("https://reqres.in/api/users?page=2")

        .then()
            .log().ifValidationFails()
            .statusCode(200)
            .body("data.size()", greaterThan(0));
    }
}