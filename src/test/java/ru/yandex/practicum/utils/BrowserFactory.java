package ru.yandex.practicum.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class BrowserFactory {

    public static WebDriver getDriver(String browser) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--remote-allow-origins=*");

        switch (browser.toLowerCase()) {
            case "yandex":
                String driverPath = new File("src/test/resources/drivers/yandexdriver.exe").getAbsolutePath();
                System.setProperty("webdriver.chrome.driver", driverPath);


                String yandexPath = "C:\\Users\\" + System.getProperty("user.name") + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
                options.setBinary(yandexPath);

                return new ChromeDriver(options);

            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);
        }
    }
}