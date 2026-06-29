package ru.yandex.practicum.tests;

import ru.yandex.practicum.api.UserClient;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.model.UserCreds;
import ru.yandex.practicum.pages.SignInPage;
import ru.yandex.practicum.pages.SignUpPage;
import ru.yandex.practicum.utils.BaseTest;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SignUpTest extends BaseTest {

    private static final String NAME = "Тест тестыч";
    private String email;
    private static final String PASSWORD = "test321";
    private static final String INCORRECT_PASSWORD = "test";

    private SignInPage signInPage;
    private SignUpPage signUpPage;
    private UserClient userClient;


    @BeforeEach
    public void setUp() {
        super.setUp();
        userClient = new UserClient();
        email = "test" + System.currentTimeMillis() + "@test.test";
    }

    @Test
    @DisplayName("Успешная регистрация")
    public void successSignUp() {
        signUpPage =
                open("https://qa-stellarburgers.education-services.ru/register",
                        SignUpPage.class);

        signUpPage.signUp(NAME, email, PASSWORD);

        signInPage = page(SignInPage.class);
        assertTrue(signInPage.isLoginPageLoaded());
    }

    @Test
    @DisplayName("Регистрация с коротким паролем")
    public void registerWithShortPassword() {
        signUpPage =
                open("https://qa-stellarburgers.education-services.ru/register",
                        SignUpPage.class);

        signUpPage.signUp(NAME, email, INCORRECT_PASSWORD);

        signUpPage.shouldHavePasswordError();
    }

    @AfterEach
    public void cleanUp() {
        Response loginResponse = userClient.loginUser(new UserCreds(email, PASSWORD));

        if (loginResponse.statusCode() == 200) {
            String accessToken = loginResponse.path("accessToken");
            userClient.removeUser(accessToken);
        }
    }
}
