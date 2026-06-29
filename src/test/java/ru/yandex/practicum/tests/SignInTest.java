package ru.yandex.practicum.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.api.UserClient;
import ru.yandex.practicum.model.User;
import ru.yandex.practicum.pages.*;
import ru.yandex.practicum.utils.BaseTest;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

public class SignInTest extends BaseTest {

    private static final String NAME = "Тест тестыч";
    private String email;
    private static final String PASSWORD = "test321";
    private String accessToken;

    private UserClient userClient;
    private User user;
    private HomePage homePage;
    private SignUpPage signUpPage;
    private ForgotPasswordPage forgotPasswordPage;
    private SignInPage signInPage;
    private NavBar navBar;

    @BeforeEach
    public void setUp() {
        super.setUp();

        userClient = new UserClient();
        email = "test" + System.currentTimeMillis() + "@test.test";
        user = new User(email, PASSWORD, NAME);

        accessToken = userClient.createUser(user).then().extract().path("accessToken");
    }

    @Test
    @DisplayName("Вход по кнопке Войти в аккаунт на главной")
    public void loginFromHomePageTest() {
        homePage = open("https://qa-stellarburgers.education-services.ru",
                HomePage.class);
        homePage.clickSignInButton();

        signInPage = page(SignInPage.class);
        signInPage.isLoginPageLoaded();
        signInPage.signIn(email, PASSWORD);

        homePage.checkOrderButtonIsVisible();
    }

    @Test
    @DisplayName("Вход через кнопку Личный кабинет")
    public void loginFromPersonalAccountButtonTest() {
        homePage = open("https://qa-stellarburgers.education-services.ru",
                HomePage.class);

        navBar = page(NavBar.class);
        navBar.clickPersonalAccountButton();

        signInPage = page(SignInPage.class);
        signInPage.isLoginPageLoaded();
        signInPage.signIn(email, PASSWORD);

        homePage.checkOrderButtonIsVisible();
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegistrationPageTest() {
        signUpPage = open("https://qa-stellarburgers.education-services.ru/register",
                SignUpPage.class);
        signUpPage.clickSignInLink();

        signInPage = page(SignInPage.class);
        signInPage.isLoginPageLoaded();
        signInPage.signIn(email, PASSWORD);

        homePage = page(HomePage.class);
        homePage.checkOrderButtonIsVisible();
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPasswordPageTest() {
        forgotPasswordPage = open("https://qa-stellarburgers.education-services.ru/forgot-password",
                ForgotPasswordPage.class);
        forgotPasswordPage.clickLoginLink();

        signInPage = page(SignInPage.class);
        signInPage.isLoginPageLoaded();
        signInPage.signIn(email, PASSWORD);

        homePage = page(HomePage.class);
        homePage.checkOrderButtonIsVisible();
    }


    @AfterEach
    public void cleanUp() {
        if (accessToken != null) {
            userClient.removeUser(accessToken);
        }
    }
}
