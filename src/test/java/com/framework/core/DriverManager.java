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
        // If accessed before driver start, try to detect
        if (ANDROID_TV_UDID.isEmpty()) {
            try {
                ANDROID_TV_UDID = getConnectedDevice();
            } catch (Exception e) {
                // In Docker, auto-detection fails if not connected.
                // We should NOT fallback to a random IP.
                // Let it remain empty so the runner knows it's missing.
                System.err.println("⚠️ Automatic device detection failed: " + e.getMessage());
            }
        }
        return ANDROID_TV_UDID;
    }

    private static String getConnectedDevice() throws Exception {
        System.out.println("🔍 Detecting connected ADB devices...");
        
        String adbCommand = "adb";
        String userHome = System.getProperty("user.home");
        String specificAdbPath = userHome + "/Library/Android/sdk/platform-tools/adb";
        
        if (new File(specificAdbPath).exists()) {
            adbCommand = specificAdbPath;
        }

        Process process = Runtime.getRuntime().exec(adbCommand + " devices");
        java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
        String line;
        String deviceId = "";
        
        while ((line = reader.readLine()) != null) {
            if (line.endsWith("device")) {
                deviceId = line.split("\\s+")[0];
                // Prefer the first one found
                break;
            }
        }
        reader.close();

        if (deviceId.isEmpty()) {
            throw new RuntimeException("❌ No ADB device found! Please connect a device or start an emulator.");
        }
        
        System.out.println("✅ Found Device: " + deviceId);
        return deviceId;
    }
}
