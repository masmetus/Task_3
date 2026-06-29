package ru.yandex.practicum.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserFactory {

    private static final String YANDEX_PATH =
            "C:\\Users\\masmetus\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";

    public static WebDriver getDriver(String browser) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        if ("yandex".equalsIgnoreCase(browser)) {

            WebDriverManager.chromedriver()
                    .driverVersion("148.0.7778.178")
                    .setup();

            options.setBinary(YANDEX_PATH);

        } else {

            WebDriverManager.chromedriver().setup();
        }

        return new ChromeDriver(options);
    }
}
