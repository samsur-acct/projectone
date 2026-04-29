package com.project.framework.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.project.framework.report.RunManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String folder = RunManager.getScreenshotFolder();

            File dir = new File(folder);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String path = folder + "/" + testName + ".png";

            Files.copy(src.toPath(), Paths.get(path));

            System.out.println("📸 Screenshot saved: " + path);

            return path;

        } catch (Exception e) {
            throw new RuntimeException("Screenshot failed", e);
        }
    }
}