package ru.yandex.practicum.utils;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        Configuration.timeout = 10000;
        Configuration.pageLoadStrategy = "eager";

        String browser = System.getProperty("browser", "chrome");

        driver = BrowserFactory.getDriver(browser);

        WebDriverRunner.setWebDriver(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            WebDriverRunner.closeWebDriver();
        }
    }
}