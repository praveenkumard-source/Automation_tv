package com.framework.config;

import io.qameta.allure.Allure;
import org.testng.annotations.BeforeSuite;

public class EnvironmentInfo {

    @BeforeSuite(alwaysRun = true)
    public void setEnvironment() {

        Allure.addAttachment("Platform", "Android TV");
        Allure.addAttachment("Automation", "Appium + TestNG");
        Allure.addAttachment("Device", "192.168.204.103");
        Allure.addAttachment("Build", "v1.13");
        Allure.addAttachment("Execution Type", "Sanity");
    }
}
