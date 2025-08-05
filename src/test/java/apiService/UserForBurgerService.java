package apiService;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

public class UserForBurgerService {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/";
    private static final String CREATE_USER_URL_PATH = "/api/auth/register";
    private static final String LOGIN_USER_URL_PATH = "/api/auth/login";
    private static final String USER_URL_PATH = "/api/auth/user";

    private static final RequestSpecification REQUEST_SPECIFICATION = new RequestSpecBuilder()
            .setBaseUri(BASE_URL)
            .addHeader("Content-type", "application/json")
            .log(LogDetail.ALL)
            .addFilter(new AllureRestAssured())
            .build();

    private static final ResponseSpecification RESPONSE_SPECIFICATION = new ResponseSpecBuilder()
            .log(LogDetail.ALL)
            .build();

    @Step("Создать пользователя")
    public ValidatableResponse createUser(User user) {
        return given()
                .spec(REQUEST_SPECIFICATION)
                .body(user)
                .post(CREATE_USER_URL_PATH)
                .then()
                .spec(RESPONSE_SPECIFICATION);
    }

    @Step("Залогиниться пользователем")
    public ValidatableResponse loginUser(Credentials credentials) {
        return given()
                .spec(REQUEST_SPECIFICATION)
                .body(credentials)
                .post(LOGIN_USER_URL_PATH)
                .then()
                .spec(RESPONSE_SPECIFICATION);
    }
    @Step("Удалить пользователя")
    public ValidatableResponse deleteUser(String authToken) {
        return given()
                .spec(REQUEST_SPECIFICATION)
                .header("Authorization", authToken)
                .delete(USER_URL_PATH)
                .then()
                .spec(RESPONSE_SPECIFICATION);
    }


}