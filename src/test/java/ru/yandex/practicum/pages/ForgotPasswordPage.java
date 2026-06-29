package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class ForgotPasswordPage {

    // Локатор ссылки на вход
    private final SelenideElement signInLink = $(By.linkText("Войти"));


    @Step("Вход через страницу восстановления пароля")
    public void clickLoginLink() {
        signInLink.click();
    }
}
