package ru.yandex.practicum.utils;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        String yandexPath = System.getenv("YANDEX_PATH");
        if ("yandex".equalsIgnoreCase(browser)) {
            Configuration.browser = "chrome";
            if (yandexPath != null) {
                Configuration.browserBinary = yandexPath;
                System.out.println("DEBUG: Yandex binary set to " + yandexPath);
            } else {
                System.out.println("DEBUG: YANDEX_PATH is NULL! Starting default Chrome.");
            }
        } else {
            Configuration.browser = "chrome";
        }
    }
}
