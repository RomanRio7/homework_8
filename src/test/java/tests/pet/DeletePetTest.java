package tests.pet;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

public class DeletePetTest {

    private final long petId = 8L;

    @Test
    void deleteExistingPet_shouldReturn200() {
        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .delete("/pet/" + petId)
                .then()
                .statusCode(200);
    }

    @Test
    void deleteNonExistingPet_shouldReturn404() {
        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .delete("/pet/9999999")
                .then()
                .statusCode(404);
    }
}
