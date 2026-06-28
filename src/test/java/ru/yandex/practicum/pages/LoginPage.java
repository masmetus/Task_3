package ru.yandex.practicum.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import static com.codeborne.selenide.Condition.visible;

public class LoginPage {

    // Локатор почты
    @FindBy(how = How.XPATH, using = "//label[text()='Email']/following-sibling::input")
    private SelenideElement emailField;

    // Локатор пароля
    @FindBy(how = How.XPATH, using = "//label[text()='Пароль']/following-sibling::input")
    private SelenideElement passwordField;

    // Локатор кнопки входа
    @FindBy(how = How.XPATH, using = ".//button[text()='Войти']")
    private SelenideElement signInButton;

    public void setEmailField(String email) {
        emailField.setValue(email);
    }

    public void setPasswordField(String password) {
        passwordField.setValue(password);
    }

    public void clickSignInButton() {
        signInButton.click();
    }

    public void singIn(String email, String password) {
        setEmailField(email);
        setPasswordField(password);
        clickSignInButton();
    }

    public boolean isLoginPageLoaded() {
        signInButton.shouldBe(visible);
        return true;
    }


}
