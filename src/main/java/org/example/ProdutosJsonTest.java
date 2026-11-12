package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ProdutosJsonTest {
    @Test
    public void testeInfoItens(){
        given()
                .when()
                    .get("https://dummyjson.com/products/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("title", containsString("Essence"))
                .body("price", greaterThan(0.0F))
        ;

    }

    @Test
    public void dimensao(){
        given()
                .when()
                .get("https://dummyjson.com/products/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("title", containsString("Essence"))
                .body("dimensions", hasSize(2))
                .body("dimensions", hasKey("depth"))
                ;
    }

    @Test
    public void lista(){
        given()
                .when()
                .get("https://dummyjson.com/products/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("tags", hasSize(2))
                .body("tags", hasItem("beauty"));
    }
}
