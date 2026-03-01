package com.framework.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public class FireTVDriverManager {

    private static AndroidDriver driver;

    // ✅ CENTRALIZED FIRE TV CONFIG
    private static final String FIRE_TV_UDID = "192.168.208.232:5555";
    private static final String APPIUM_URL = "http://127.0.0.1:4723";

    /* ================= DRIVER ACCESS ================= */

    public static AndroidDriver getDriver() throws Exception {
        if (driver == null) {
            startDriver();
        }
        return driver;
    }

    /* ================= DRIVER START ================= */

    private static void startDriver() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setUdid(FIRE_TV_UDID);          // ✅ FIXED
        options.setDeviceName("FireTV");
        options.setNoReset(true);

        driver = new AndroidDriver(
                new URL(APPIUM_URL),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("📱 Fire TV Appium Session Started");
    }

    /* ================= DRIVER QUIT ================= */

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("🛑 Fire TV Driver Quit");
        }
    }

    /* ================= UDID ACCESS ================= */

    public static String getUdid() {
        return FIRE_TV_UDID;
    }
}
