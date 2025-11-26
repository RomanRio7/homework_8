package tests.pet;

import dto.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.assertj.core.api.Assertions.assertThat;

public class AddPetTest extends BasePetTest {

    @Test
    void addPet_shouldReturn200_andSameData() {
        Pet newPet = randomPet();

        Pet createdPet = RestAssured.given(PetStoreSpecs.requestSpec)
                .log().all()
                .body(newPet)
                .when()
                .post("/pet")
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse)
                .extract()
                .as(Pet.class);

        assertThat(createdPet).usingRecursiveComparison()
                .isEqualTo(newPet);

        deletePetIfExists(createdPet.getId());
    }
}
