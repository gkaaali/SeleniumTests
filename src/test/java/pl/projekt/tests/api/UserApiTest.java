package pl.projekt.tests.api;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import api.models.UserPayload;
import api.services.UserService;

import static org.assertj.core.api.Assertions.assertThat;

public class UserApiTest {

    private final UserService userService = new UserService();

    @Test
    public void shouldCreateUserSuccessfully() {
        UserPayload user = UserPayload.builder().build();

        Response response = userService.createUser(user);

        assertThat(response.statusCode())
                .as("Status code should be 201")
                .isEqualTo(201);

        assertThat(response.jsonPath().getString("name"))
                .isEqualTo("Morpheus");

        assertThat(response.jsonPath().getString("id"))
                .isNotNull()
                .isNotEmpty();
    }
}