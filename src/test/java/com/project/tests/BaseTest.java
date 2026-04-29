package com.project.tests;

import com.project.framework.driver.DriverFactory;
import com.project.framework.driver.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    @BeforeEach
    public void setup() {
        var driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);

        driver.manage().window().maximize();
    }

    @AfterEach
    public void teardown() {
        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
    }
}