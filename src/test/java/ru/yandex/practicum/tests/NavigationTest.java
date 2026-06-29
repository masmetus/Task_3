package ru.yandex.practicum.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.api.UserClient;
import ru.yandex.practicum.model.User;
import ru.yandex.practicum.pages.HomePage;
import ru.yandex.practicum.pages.NavBar;
import ru.yandex.practicum.pages.ProfilePage;
import ru.yandex.practicum.pages.SignInPage;
import ru.yandex.practicum.utils.BaseTest;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

public class NavigationTest extends BaseTest {

    private static final String NAME = "Тест тестыч";
    private String email;
    private static final String PASSWORD = "test321";
    private String accessToken;
    private SignInPage signInPage;
    private NavBar navBar;
    private ProfilePage profilePage;
    private HomePage homePage;
    private UserClient userClient;


    @BeforeEach
    public void setUp() {
        super.setUp();
        userClient = new UserClient();
        createUserAndLogin();
    }


    @Test
    @DisplayName("Переход в личный кабинет через кнопку в хедере")
    public void shouldNavigateToProfilePage() {
        navBar = page(NavBar.class);
        navBar.clickPersonalAccountButton();

        profilePage = page(ProfilePage.class);
        profilePage.shouldHaveExitButton();
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void shouldNavigateToConstructorFromProfilePage() {
        navBar = page(NavBar.class);
        navBar.clickPersonalAccountButton();

        profilePage = page(ProfilePage.class);
        profilePage.shouldHaveExitButton();

        navBar.clickConstructorButton();

        homePage = page(HomePage.class);
        homePage.shouldHaveConstructorTitle();
    }

    @Test
    @DisplayName("Выход из аккаунта")
    public void shouldNavigateToSignInPageAfterLogOut() {
        navBar = page(NavBar.class);
        navBar.clickPersonalAccountButton();

        profilePage = page(ProfilePage.class);
        profilePage.shouldHaveExitButton();
        profilePage.exitButtonClick();

        signInPage = page(SignInPage.class);
        signInPage.isLoginPageLoaded();
    }

    @Test
    @DisplayName("Переход из личного кабинета на главную по клику на логотип")
    public void shouldNavigateToMainPageByLogoClick() {
        navBar = page(NavBar.class);
        navBar.clickPersonalAccountButton();

        profilePage = page(ProfilePage.class);
        profilePage.shouldHaveExitButton();

        navBar.clickLogoLink();

        homePage = page(HomePage.class);
        homePage.shouldHaveConstructorTitle();
    }

    @AfterEach
    public void cleanUp() {
        if (accessToken != null) {
            userClient.removeUser(accessToken);
        }
    }

    private void createUserAndLogin() {
        email = "test" + System.currentTimeMillis() + "@test.test";
        User user = new User(email, PASSWORD, NAME);
        accessToken = userClient.createUser(user)
                .then()
                .extract()
                .path("accessToken");

        open("https://qa-stellarburgers.education-services.ru/login", SignInPage.class)
                .signIn(email, PASSWORD);

    }
}
