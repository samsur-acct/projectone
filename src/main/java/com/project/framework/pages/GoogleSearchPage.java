package com.project.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleSearchPage extends BasePage {

    private By searchBox = By.name("q");

    public GoogleSearchPage(WebDriver driver) {
        super(driver);
    }

    public void search(String text) {
        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchBox).submit();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}