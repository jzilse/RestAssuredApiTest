package org.example;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SuitTestesContrato{
    @Test
    public void validacaoCompletaRecurso() {
        given()
                .when()
                .get("https://pokeapi.co/api/v2/pokemon/pikachu")
                .then()
                .statusCode(200)
                .body(is(notNullValue()))
                .body(containsString("electric"))
                .body("name", is("pikachu"))
                .body("base_experience", greaterThan(100))
                .body("species.name", is("pikachu"))
                .body("sprites.front_default", is(notNullValue()))
                .body("abilities", hasSize(2))
                .body("abilities.ability.name", is(Arrays.asList("static", "lightning-rod")))
                .body("types[0].type.name", is("electric"))
        ;
    }

    @Test
    public void ValidacaoListaRaiz() {
        given()
                .when()
                .get("https://pokeapi.co/api/v2/type")
                .then()
                .statusCode(200)
                .body("results.name", hasItems("fire", "water", "grass"))
                .body("results.name", hasSize(20))
        ;
    }


    @Test
    public void cenarioNegativo() {
        given()
                .when()
                .get("https://pokeapi.co/api/v2/pokemon/kurama")
                .then()
                .statusCode(404)
                .body("message", is("Not Found"));
    }
}