package api.services;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.models.UserPayload;

import static io.restassured.RestAssured.given;

public class UserService {

    private static final String BASE_URL = "https://reqres.in/api";
    private static final String USERS_ENDPOINT = "/users";

    public Response createUser(UserPayload userPayload) {
        return given() // Teraz to zadziała
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(userPayload)
                .when()
                .post(USERS_ENDPOINT)
                .then()
                .log().ifError()
                .extract().response();
    }
}