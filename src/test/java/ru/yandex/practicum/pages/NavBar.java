package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class NavBar {

    // Локатор кнопки Конструктор
    private final SelenideElement constructorButton = $x(".//p[text()='Конструктор']");

    // Локатор кнопки Лента заказов
    private final SelenideElement orderListButton = $x(".//p[text()='Лента Заказов']");

    // Локатор логотипа
    private final SelenideElement logoLink = $("a[href='/']");

    // Локатор кнопки Личный кабинет
    private final SelenideElement personalAccountButton = $x(".//p[text()='Личный Кабинет']");


    @Step("Клик по кнопке Конструктор")
    public void clickConstructorButton(){
        constructorButton.click();
    }

    @Step("Клик по кнопке Список Заказов")
    public void clickOrderListButton(){
        orderListButton.click();
    }

    @Step("Клик по логотипу")
    public void clickLogoLink(){
        logoLink.click();
    }

    @Step("Клик по кнопке Личный Кабинет")
    public void clickPersonalAccountButton() {
        personalAccountButton.click();
    }
}
