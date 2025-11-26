package tests.pet;

import dto.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.assertj.core.api.Assertions.assertThat;

public class GetPetTest extends BasePetTest {

    @Test
    void getExistingPet_shouldReturnSameData() {
        Pet pet = createPetInStore(randomPet());

        Pet actualPet = RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .get("/pet/" + pet.getId())
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse)
                .extract()
                .as(Pet.class);

        assertThat(actualPet).usingRecursiveComparison()
                .isEqualTo(pet);

        deletePetIfExists(pet.getId());
    }

    @Test
    void getNonExistingPet_shouldReturn404() {
        long nonExistingPetId = Long.MAX_VALUE;

        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .get("/pet/" + nonExistingPetId)
                .then()
                .log().all()
                .spec(PetStoreSpecs.notFoundResponse);
    }
}
