package tests.pet;

import dto.*;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import specs.PetStoreSpecs;

import java.util.List;

import static org.hamcrest.Matchers.*;

public class AddPetTest {

    @Test
    void addPet_shouldReturn200_andSameData() {
        Pet newPet = Pet.builder()
                .id(8L)
                .category(Category.builder()
                        .id(8L)
                        .name("string")
                        .build())
                .name("doggie")
                .photoUrls(List.of("string"))
                .tags(List.of(Tag.builder()
                        .id(8L)
                        .name("string")
                        .build()))
                .status("available")
                .build();

        RestAssured.given(PetStoreSpecs.requestSpec)
                .log().all() // логируем запрос
                .body(newPet)
                .when()
                .post("/pet")
                .then()
                .log().all() // логируем ответ
                .statusCode(200)
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"))
                .body("category.name", equalTo("string"));
    }
}
