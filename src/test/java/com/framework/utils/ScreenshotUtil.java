package com.framework.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {

    public static void takeScreenshot(AndroidDriver driver, String fullPath) throws Exception {

        File src = driver.getScreenshotAs(OutputType.FILE);
        File dest = new File(fullPath);

        Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("📸 Screenshot saved: " + dest.getAbsolutePath());
    }
}
