package tests.pet;

import dto.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.hamcrest.Matchers.equalTo;

public class DeletePetTest extends BasePetTest {

    @Test
    void deleteExistingPet_shouldReturn200_and404Afterwards() {
        Pet pet = createPetInStore(randomPet());

        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .delete("/pet/" + pet.getId())
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse);

        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .get("/pet/" + pet.getId())
                .then()
                .log().all()
                .spec(PetStoreSpecs.notFoundResponse);
    }

    @Test
    void deleteNonExistingPet_shouldReturn200() {
        long nonExistingPetId = Long.MAX_VALUE;

        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .delete("/pet/" + nonExistingPetId)
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(nonExistingPetId)));
    }
}
