package ru.yandex.practicum.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.pages.HomePage;
import ru.yandex.practicum.utils.BaseTest;

import static com.codeborne.selenide.Selenide.open;

public class ConstructorTest extends BaseTest {

    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        super.setUp();
        homePage = open("https://qa-stellarburgers.education-services.ru",
                HomePage.class);
    }

    @Test
    @DisplayName("Переход в раздел 'Начинки'")
    public void shouldHaveFillingTabActive() {
        homePage.clickFillingButton();
        homePage.shouldHaveFillingTitle();
    }

    @Test
    @DisplayName("Переход в раздел 'Соусы'")
    public void shouldHaveSauceTabActive() {
        homePage.clickSauceButton();
        homePage.shouldHaveSauceTitle();
    }

    @Test
    @DisplayName("Переход в раздел 'Булки'")
    public void shouldHaveBunTabActive() {
        homePage.clickSauceButton();
        homePage.clickBunButton();
        homePage.shouldHaveBunTitle();
    }
}
