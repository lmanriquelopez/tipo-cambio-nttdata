package com.bancoabc;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class ExchangeResourceTest {

    @Test
    public void testExchangeEndpoint() {
        given()
                .queryParam("dni", "12345678")
                .when().get("/exchange")
                .then()
                .statusCode(200)
                .body(containsString("compra")); // asumiendo que la API externa devuelve JSON con "compra"
    }
}