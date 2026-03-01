package com.framework.listeners;

import com.framework.core.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            if (DriverManager.getDriver() != null) {

                byte[] screenshot =
                        ((TakesScreenshot) DriverManager.getDriver())
                                .getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment(
                        "Failure Screenshot",
                        new ByteArrayInputStream(screenshot)
                );
            }
        } catch (Exception e) {
            System.out.println("⚠ Unable to capture screenshot on failure");
            e.printStackTrace();
        }
    }
}
