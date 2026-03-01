package com.framework.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import com.framework.config.ConfigLoader;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    public static AndroidDriver driver;

    private static String ANDROID_TV_UDID = ConfigLoader.get("ANDROID_TV_UDID");

    public static AndroidDriver getDriver() throws Exception {
        if (driver == null) {
            startDriver();
        }
        return driver;
    }

    private static void startDriver() throws Exception {

        // Auto-detect device if not set in config or manually
        if (ANDROID_TV_UDID.isEmpty()) {
            ANDROID_TV_UDID = getConnectedDevice();
        }
        
        System.out.println("📱 Connecting to Device: " + ANDROID_TV_UDID);

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setUdid(ANDROID_TV_UDID);
        options.setDeviceName("AndroidTV");
        options.setNoReset(true);

        String appiumUrl = ConfigLoader.get("APPIUM_URL");
        if (appiumUrl == null || appiumUrl.trim().isEmpty()) {
            appiumUrl = "http://127.0.0.1:4723";
        }
        driver = new AndroidDriver(
                new URL(appiumUrl),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("📱 Appium Session Started");
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static String getUdid() {
        if (ANDROID_TV_UDID == null || ANDROID_TV_UDID.isEmpty()) {
            throw new RuntimeException("❌ UDID is not set! In Remote Architecture, you must provide ANDROID_TV_UDID via ConfigLoader.");
        }
        return ANDROID_TV_UDID;
    }

    private static String getConnectedDevice() throws Exception {
        throw new RuntimeException("❌ Local ADB Auto-Detection is disabled in Remote Architecture.");
    }
}
