package ru.yandex.practicum.utils;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class BaseTest {

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;

        WebDriver driver = BrowserFactory.getDriver(browser);
        WebDriverRunner.setWebDriver(driver);
    }

    @AfterEach
    public void tearDown() {
        WebDriverRunner.closeWebDriver();
    }
}