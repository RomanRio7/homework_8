package tests.pet;

import dto.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import static org.assertj.core.api.Assertions.assertThat;

public class UpdatePetTest extends BasePetTest {

    @Test
    void updateExistingPet_shouldReturnUpdatedData() {
        Pet originalPet = createPetInStore(randomPet());

        Pet updatedPet = Pet.builder()
                .id(originalPet.getId())
                .category(originalPet.getCategory())
                .name(originalPet.getName() + " Updated")
                .photoUrls(originalPet.getPhotoUrls())
                .tags(originalPet.getTags())
                .status("sold")
                .build();

        Pet responsePet = RestAssured.given(PetStoreSpecs.requestSpec)
                .body(updatedPet)
                .when()
                .put("/pet")
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse)
                .extract()
                .as(Pet.class);

        assertThat(responsePet).usingRecursiveComparison()
                .isEqualTo(updatedPet);

        deletePetIfExists(originalPet.getId());
    }
}
