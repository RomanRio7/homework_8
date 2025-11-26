package tests.pet;

import dto.Category;
import dto.Pet;
import dto.Tag;
import io.restassured.RestAssured;
import net.datafaker.Faker;
import specs.PetStoreSpecs;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class BasePetTest {

    protected final Faker faker = new Faker();

    protected Pet randomPet() {
        long id = ThreadLocalRandom.current().nextLong(1_000_000L, 9_999_999L);

        Category category = Category.builder()
                .id(ThreadLocalRandom.current().nextLong(1, 1_000))
                .name(faker.animal().name())
                .build();

        Tag tag = Tag.builder()
                .id(ThreadLocalRandom.current().nextLong(1, 1_000))
                .name(faker.funnyName().name())
                .build();

        return Pet.builder()
                .id(id)
                .category(category)
                .name(faker.dog().name())
                .photoUrls(List.of(faker.internet().url()))
                .tags(List.of(tag))
                .status("available")
                .build();
    }

    protected Pet createPetInStore(Pet pet) {
        return RestAssured.given(PetStoreSpecs.requestSpec)
                .log().all()
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .log().all()
                .spec(PetStoreSpecs.successResponse)
                .extract()
                .as(Pet.class);
    }

    protected void deletePetIfExists(long id) {
        RestAssured.given(PetStoreSpecs.requestSpec)
                .when()
                .delete("/pet/" + id)
                .then()
                .log().all();
    }
}