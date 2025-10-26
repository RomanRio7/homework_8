package tests.pet;

import dto.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.hamcrest.Matchers.equalTo;

public class UpdatePetTest {

    @Test
    void updateExistingPet_shouldReturnUpdatedData() {
        Pet updatedPet = Pet.builder()
                .id(8L)
                .name("Rex Updated")
                .status("sold")
                .build();

        RestAssured.given(PetStoreSpecs.requestSpec)
                .body(updatedPet)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("Rex Updated"))
                .body("status", equalTo("sold"));
    }
}
