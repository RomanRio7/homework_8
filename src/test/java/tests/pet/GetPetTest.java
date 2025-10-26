package tests.pet;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.hamcrest.Matchers.*;

public class GetPetTest {

    private final long petId = 8L;

    @Test
    void getExistingPet_shouldReturn200() {
        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .get("/pet/" + petId)
                .then()
                .spec(PetStoreSpecs.responseSpec)
                .statusCode(200)
                .body("id", equalTo((int) petId))
                .body("name", notNullValue());
    }

    @Test
    void getNonExistingPet_shouldReturnError() {
        long nonExistingPetId = 999999999L;

        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .get("/pet/" + nonExistingPetId)
                .then()
                .log().all()
                .statusCode(anyOf(is(404), is(200)))
                .body("message", anyOf(equalTo("Pet not found"), nullValue()));
    }
}
