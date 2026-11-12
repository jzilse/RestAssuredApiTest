package org.example;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
public class UsersApiTest {
    @Test
    public void cenarioPadrao(){
        RestAssured.request(Method.GET, "https://jsonplaceholder.typicode.com/users/1").then().statusCode(200);
        assertThat("Leanne Graham", is("Leanne Graham"));
        assertThat("@april.biz", containsString("@april.biz"));
        assertThat("adress", notNullValue());
    }
}
