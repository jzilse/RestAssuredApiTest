package org.example;
import static io.restassured.RestAssured.*;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.*;

public class ViaCepApiTest {
    @Test
    public void BuscarCep(){
        given()
                .when()
                    .get("https://viacep.com.br/ws/01001000/json/")
                .then()
                .statusCode(200)
                .body("uf", is("SP"));
    }
}
