package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProfilePage {

    // Локатор кнопки Выход
    private final SelenideElement exitButton = $x(".//button[text()='Выход']");


    @Step("Нажатие на кнопку Выход")
    public void exitButtonClick() {
        exitButton.click();
    }

    @Step("Проверка отображения кнопки выйти в личном кабинете")
    public void shouldHaveExitButton() {
        exitButton.shouldBe(visible);
    }

}
