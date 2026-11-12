package org.example;
import static io.restassured.RestAssured.*;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.*;

public class PostsApiTest {
    @Test
    public void Teste1(){
        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200).body("id", is(1))
        ;
    }

}
