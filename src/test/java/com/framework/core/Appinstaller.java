package com.framework.core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.File;
import com.framework.config.ConfigLoader;

public class Appinstaller {

    private static String runBlockingCmd(String... command) throws Exception {

        System.out.println("CMD ▶ " + String.join(" ", command));

        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process process = pb.start();

        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                output.append(line).append("\n");
            }
        }

        int exitCode = process.waitFor();
        System.out.println("CMD EXIT CODE ▶ " + exitCode);

        if (exitCode != 0) {
            throw new RuntimeException(
                    "ADB command failed: " + String.join(" ", command) + "\nOutput:\n" + output.toString());
        }
        return output.toString();
    }

    // 🔥 DEVICE-AWARE METHODS

    public static String getAdbCommand() {
        String configAdb = ConfigLoader.get("ADB_PATH");
        if (!configAdb.isEmpty()) {
            return configAdb;
        }

        String userHome = System.getProperty("user.home");
        String specificAdbPath = userHome + "/Library/Android/sdk/platform-tools/adb";
        if (new java.io.File(specificAdbPath).exists()) {
            return specificAdbPath;
        }
        return "adb";
    }

    public static void connect(String udid) throws Exception {
        System.out.println("⚠️ Connect command is no longer supported locally. Ensure the Remote Appium Server is connected to: " + udid);
    }

    public static void verifyConnection() throws Exception {
        System.out.println("⚠️ Verify connection command is no longer supported locally. Check the Remote Appium Server.");
    }

    public static void connectingdevice(String udid) throws Exception {
        System.out.println("⚠️ Connecting device is no longer supported locally. Ensure the Remote Appium Server is connected to: " + udid);
    }

    public static void forceStop(String udid, String packageName) throws Exception {
        System.out.println("🛑 Terminating App: " + packageName);
        DriverManager.getDriver().terminateApp(packageName);
    }

    public static void install(String udid, String apkPath) throws Exception {
        System.out.println("⬇️ Pushing and Installing App: " + apkPath);
        File apkFile = new File(apkPath);
        if(!apkFile.exists()) {
             System.out.println("⚠️ APK file not found locally in container at: " + apkPath + ". Ensure it is mounted or copied in the Dockerfile. Attempting normal install just in case it's a URL or pre-existing on host.");
             DriverManager.getDriver().installApp(apkPath);
             return;
        }

        // Upload to Remote Server Temp
        byte[] fileContent = java.nio.file.Files.readAllBytes(apkFile.toPath());
        String remoteDestination = "/data/local/tmp/" + apkFile.getName();

        try {
            System.out.println("☁️ Pushing " + apkFile.length() + " bytes to device tmp...");
            // Push directly to the android device via appium
            DriverManager.getDriver().pushFile(remoteDestination, fileContent);
            System.out.println("☁️ Successfully pushed to " + remoteDestination);
            
            // Install the pushed file
            DriverManager.getDriver().installApp(remoteDestination);
            System.out.println("✅ App Installed successfully from pushed file.");
        } catch (Exception e) {
             System.out.println("⚠️ Warning: Failed pushing file to device temp. Falling back to native driver.installApp just in case Appium handles it automatically. Error: " + e.getMessage());
             DriverManager.getDriver().installApp(apkPath);
        }
    }

    public static void uninstall(String udid, String packageName) throws Exception {
        System.out.println("🗑️ Uninstalling App: " + packageName);
        DriverManager.getDriver().removeApp(packageName);
    }
}
