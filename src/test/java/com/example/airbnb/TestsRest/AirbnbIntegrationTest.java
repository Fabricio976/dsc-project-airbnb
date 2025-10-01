package com.example.airbnb.TestsRest;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AirbnbIntegrationTest extends BaseIntegrationTest {

    private static Long createdHouseId;
    private static Long createdBookingId;


    @Test
    @Order(1)
    public void testProprietario_CAdastraCasa_Sucesso() {
        Map<String, Object> newHouse = new HashMap<>();
        newHouse.put("title", "Casa de Campo Maravilhosa");
        newHouse.put("description", "Perfeita para relaxar no fim de semana.");
        newHouse.put("location", "Petrópolis, RJ");
        newHouse.put("price", 600.00);

        createdHouseId = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + landlordToken)
                .body(newHouse)
                .when()
                .post("/houses")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("Casa de Campo Maravilhosa"))
                .extract()
                .jsonPath().getLong("id");
    }

    @Test
    @Order(2)
    public void testCadastraCasa_PorUmUsuarioInquilino_403() {// nao tem autorização
        Map<String, Object> newHouse = new HashMap<>();
        newHouse.put("title", "Casa Ilegal");
        newHouse.put("description", "Esta casa não deveria ser criada.");
        newHouse.put("location", "Nowhere");
        newHouse.put("price", 100.00);

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + tenantToken)
                .body(newHouse)
                .when()
                .post("/houses")
                .then()
                .statusCode(403);
    }

    @Test
    @Order(3)
    public void testListaTodasAsCasas() {
        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + tenantToken)
                .when()
                .get("/houses")
                .then()
                .statusCode(200)
                .body("content", not(empty()))
                .body("content[0].title", equalTo("Casa de Campo Maravilhosa"));
    }

    @Test
    @Order(4)
    public void testCriaReserva_Success() {
        Map<String, Object> newBooking = new HashMap<>();
        newBooking.put("houseId", createdHouseId);
        newBooking.put("checkIn", "2025-12-26T00:00:00");
        newBooking.put("checkOut", "2025-12-28T00:00:00");

        createdBookingId = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + tenantToken)
                .body(newBooking)
                .when()
                .post("/booking")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .extract()
                .jsonPath()
                .getLong("id");
    }

    @Test
    @Order(5)
    public void testCriaREserva_ComcheckOutMenor_409() {
        Map<String, Object> overlappingBooking = new HashMap<>();
        overlappingBooking.put("houseId", createdHouseId);
        overlappingBooking.put("checkIn", "2025-12-26T00:00:00");
        overlappingBooking.put("checkOut", "2025-12-25T00:00:00");

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + tenantToken)
                .body(overlappingBooking)
                .when()
                .post("/booking")
                .then()
                .statusCode(409);
    }


    @Test
    @Order(7)
    public void testCancela_Reserva() {
        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + tenantToken)
                .when()
                .delete("/booking/" + createdBookingId)
                .then()
                .statusCode(204);
    }
}
