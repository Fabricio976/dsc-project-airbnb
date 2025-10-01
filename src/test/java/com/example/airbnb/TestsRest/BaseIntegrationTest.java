package com.example.airbnb.TestsRest;

import com.example.airbnb.dto.AuthRequestDTO;
import com.example.airbnb.dto.UserRegisterDTO;
import com.example.airbnb.model.enuns.RoleName;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.util.Random;
import java.util.UUID;
import java.util.Calendar;
import java.util.Date;

import static io.restassured.RestAssured.given;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public abstract class BaseIntegrationTest {

    @LocalServerPort
    protected int port;

    protected String landlordToken;
    protected String tenantToken;
    protected String landlordEmail;
    protected String tenantEmail;
    protected String landlordCpf;
    protected String tenantCpf;

    @BeforeAll
    public void baseSetup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        RestAssured.basePath = "/airbnb";

        registerLandlord();
        registerTenant();
    }

    protected void registerLandlord() {
        landlordEmail = "landlord_" + UUID.randomUUID() + "@test.com";
        landlordCpf = generateUniqueCpf();

        UserRegisterDTO landlordDTO = new UserRegisterDTO(
                landlordEmail,
                "password123",
                landlordCpf,
                "11999999999",
                RoleName.ROLE_LANDLORD,
                "Landlord User",
                createDate(1990, 6, 15)
        );

        given()
                .contentType(ContentType.JSON)
                .body(landlordDTO)
                .when()
                .post("/auth/register/landlord")
                .then()
                .statusCode(201);

        AuthRequestDTO auth = new AuthRequestDTO(landlordEmail, "password123");
        landlordToken = given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    protected void registerTenant() {
        tenantEmail = "tenant_" + UUID.randomUUID() + "@test.com";
        tenantCpf = generateUniqueCpf();

        UserRegisterDTO tenantDTO = new UserRegisterDTO(
                tenantEmail,
                "password456",
                tenantCpf,
                "11888888888",
                RoleName.ROLE_TENANT,
                "Tenant User",
                createDate(1995, 5, 5)
        );

        given()
                .contentType(ContentType.JSON)
                .body(tenantDTO)
                .when()
                .post("/auth/register/tenant")
                .then()
                .statusCode(201);

        AuthRequestDTO auth = new AuthRequestDTO(tenantEmail, "password456");
        tenantToken = given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }


    protected String generateUniqueCpf() {
        Random random = new Random();
        int[] digits = new int[11];

        for (int i = 0; i < 9; i++) {
            digits[i] = random.nextInt(10);
        }

        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += digits[i] * (10 - i);
        }
        int firstVerifier = 11 - (sum % 11);
        if (firstVerifier >= 10) firstVerifier = 0;
        digits[9] = firstVerifier;

        sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += digits[i] * (11 - i);
        }
        int secondVerifier = 11 - (sum % 11);
        if (secondVerifier >= 10) secondVerifier = 0;
        digits[10] = secondVerifier;

        return String.format("%d%d%d.%d%d%d.%d%d%d-%d%d",
                digits[0], digits[1], digits[2],
                digits[3], digits[4], digits[5],
                digits[6], digits[7], digits[8],
                digits[9], digits[10]);
    }

    protected Date createDate(int year, int month, int day) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(day, month - 1, year);
        return calendar.getTime();
    }
}
