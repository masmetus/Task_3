package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    // Локатор кнопки входа в аккаунт
    private final SelenideElement signInButton = $x(".//button[text()='Войти в аккаунт']");

    // Локатор кнопки Оформить заказ. Отображается только если пользователь залогинен
    private final SelenideElement orderButton = $x(".//button[text()='Оформить заказ']");

    // Локатор на заголовок конструктора
    private final SelenideElement constructorTitle = $x(".//h1[text()='Соберите бургер']");

    // Локаторы раздела конструктора Булки
    private final SelenideElement bunButton = $x(".//span[text()='Булки']");
    private final SelenideElement bunTitle = $x(".//div[span[text()='Булки']]");

    // Локаторы раздела конструктора Соусы
    private final SelenideElement sauceButton = $x(".//span[text()='Соусы']");
    private final SelenideElement sauceTitle = $x(".//div[span[text()='Соусы']]");

    // Локаторы раздела конструктора Начинки
    private final SelenideElement fillingButton = $x(".//span[text()='Начинки']");
    private final SelenideElement fillingTitle = $x(".//div[span[text()='Начинки']]");


    @Step("Вход в аккаунт с главной страницы")
    public void clickSignInButton() {
        signInButton.click();
    }

    @Step("Проверка, что кнопка Оформить заказ отображается")
    public void checkOrderButtonIsVisible() {
        orderButton.shouldBe(visible);
    }

    @Step("Проверка, что заголовок конструктора отображается на главной странице")
    public void shouldHaveConstructorTitle() {
        constructorTitle.shouldBe(visible);
    }

    @Step("Клик на кнопку Булки")
    public void clickBunButton() {
        bunButton.click();
    }

    @Step("Отображение заголовка Булки в конструкторе")
    public void shouldHaveBunTitle() {
        bunTitle.shouldHave(attributeMatching("class", ".*current.*"));
    }

    @Step("Клик на кнопку Соусы")
    public void clickSauceButton() {
        sauceButton.click();
    }

    @Step("Отображение заголовка Соусы в конструкторе")
    public void shouldHaveSauceTitle() {
        sauceTitle.shouldHave(attributeMatching("class", ".*current.*"));
    }

    @Step("Клик на кнопку Начинки")
    public void clickFillingButton() {
        fillingButton.click();
    }

    @Step("Отображение заголовка Начинки в конструкторе")
    public void shouldHaveFillingTitle() {
        fillingTitle.shouldHave(attributeMatching("class", ".*current.*"));
    }


}
