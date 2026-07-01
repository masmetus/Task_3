package ru.yandex.practicum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.practicum.model.User;
import ru.yandex.practicum.model.UserCreds;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String BASE_URI = "https://qa-stellarburgers.education-services.ru";
    private static final String BASE_PATH = "/api/auth/register";
    private static final String USER_DATA_PATH = "/api/auth/user";
    private static final String LOGIN_PATH = "/api/auth/login";

    @Step("Регистрация нового пользователя")
    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URI)
                .header("Content-type", "application/json")
                .and()
                .body(user)
                .when()
                .post(BASE_PATH);
    }

    @Step("Вход в систему")
    public Response loginUser(UserCreds userCreds) {
        return given()
                .baseUri(BASE_URI)
                .header("Content-type", "application/json")
                .and()
                .body(userCreds)
                .when()
                .post(LOGIN_PATH);
    }

    @Step("Удаление пользователя")
    public void removeUser(String bearerToken) {
        given()
                .baseUri(BASE_URI)
                .header("Content-type", "application/json")
                .header("Authorization", bearerToken)
                .delete(USER_DATA_PATH);
    }
}
