package com.project.framework.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.project.framework.config.ConfigLoader;

public class DriverFactory {

    public static WebDriver createDriver() {

        String browser = ConfigLoader.get("browser");
        boolean headless = Boolean.parseBoolean(
                ConfigLoader.get("headless")
        );

        if ("chrome".equalsIgnoreCase(browser)) {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }

            return new ChromeDriver(options);
        }

        throw new RuntimeException("Unsupported browser: " + browser);
    }
}