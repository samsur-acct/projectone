package com.project.tests;

import com.project.framework.config.ConfigLoader;
import com.project.framework.driver.DriverManager;
import com.project.framework.pages.GoogleSearchPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.project.tests.report.TestListener;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(TestListener.class)
public class GoogleSearchTest extends BaseTest {

    @Test
    public void searchTest() {

        DriverManager.getDriver().get(ConfigLoader.get("base.url"));

        GoogleSearchPage page = new GoogleSearchPage(DriverManager.getDriver());
        String searchTerm = ConfigLoader.getTestData("search.term");

        page.search(searchTerm);

        String title = page.getTitle();

        assertTrue(false, "FORCED FAIL");
    }

    @Test
    public void searchTest2() {

        DriverManager.getDriver().get(ConfigLoader.get("base.url"));

        GoogleSearchPage page = new GoogleSearchPage(DriverManager.getDriver());

        page.search(ConfigLoader.getTestData("search.term"));

        String title = page.getTitle();

        assertTrue(false, "FORCED FAIL");
    }

    @Test
    public void searchTest3() {

        DriverManager.getDriver().get(ConfigLoader.get("base.url"));

        GoogleSearchPage page = new GoogleSearchPage(DriverManager.getDriver());

        page.search(ConfigLoader.getTestData("search.term"));

        String title = page.getTitle();

    }
}