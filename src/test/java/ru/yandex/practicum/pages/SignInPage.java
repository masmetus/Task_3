package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class SignInPage {

    // Локатор почты
    private final SelenideElement emailField = $x("//label[text()='Email']/following-sibling::input");

    // Локатор пароля
    private final SelenideElement passwordField = $x("//label[text()='Пароль']/following-sibling::input");

    // Локатор кнопки входа
    private final SelenideElement signInButton = $x(".//button[text()='Войти']");

    public void setEmailField(String email) {
        emailField.setValue(email);
    }

    public void setPasswordField(String password) {
        passwordField.setValue(password);
    }

    public void clickSignInButton() {
        signInButton.click();
    }

    public void signIn(String email, String password) {
        setEmailField(email);
        setPasswordField(password);
        clickSignInButton();
    }

    public boolean isLoginPageLoaded() {
        signInButton.shouldBe(visible);
        return true;
    }


}
