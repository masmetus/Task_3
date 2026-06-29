package ru.yandex.practicum.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class SignUpPage {

    // Локатор имени
    private final SelenideElement nameField = $x("//label[text()='Имя']/following-sibling::input");

    // Локатор почты
    private final SelenideElement emailField = $x("//label[text()='Email']/following-sibling::input");

    // Локатор пароля
    private final SelenideElement passwordField = $x("//label[text()='Пароль']/following-sibling::input");

    // Локатор для кнопки регистрации
    private final SelenideElement signUpButton = $x(".//button[text()='Зарегистрироваться']");

    // Локатор для ссылки войти на экране регистрации
    private final SelenideElement signInLink = $(By.linkText("Войти"));

    // Локатор текста ошибки
    private final SelenideElement errorText = $x(".//p[text()='Некорректный пароль']");

    public void setNameField(String name) {
        nameField.setValue(name);
    }

    public void setEmailField(String email) {
        emailField.setValue(email);
    }

    public void setPasswordField(String password) {
        passwordField.setValue(password);
    }

    public void clickSignUpButton() {
        signUpButton.click();
    }

    public void signUp(String name, String email, String password) {
        setNameField(name);
        setEmailField(email);
        setPasswordField(password);
        clickSignUpButton();
    }

    public void clickSignInLink() {
        signInLink.click();
    }

    public void shouldHavePasswordError() {
        errorText.shouldBe(Condition.visible);
    }
}
