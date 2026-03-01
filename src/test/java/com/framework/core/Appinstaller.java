package com.framework.core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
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
        System.out.println("Trying to connect to device: " + udid);

        int attempts = 0;
        boolean connected = false;
        String output = "";

        while (attempts < 3 && !connected) {
            attempts++;
            try {
                // Remove existing connection first to ensure clean state
                try {
                    runBlockingCmd(getAdbCommand(), "disconnect", udid);
                } catch (Exception e) {
                }

                output = runBlockingCmd(getAdbCommand(), "connect", udid);
                if (output.contains("connected to")) {
                    connected = true;
                    // Additional check:
                    String devices = runBlockingCmd(getAdbCommand(), "devices");
                    // Check for both exact match and match with default port
                    if (!devices.contains(udid)) {
                        connected = false;
                        System.out.println(
                                "❌ Connect reported success, but device " + udid + " not in list. Retrying...");
                        // Try connecting with explicit port 5555 if not already present
                        if (!udid.contains(":")) {
                            System.out.println("Adding default port :5555 and retrying...");
                            runBlockingCmd(getAdbCommand(), "connect", udid + ":5555");
                        }
                    }
                } else {
                    System.out.println("⚠️ Connect failed (Attempt " + attempts + "): " + output.trim());
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                System.out.println("⚠️ Connect threw exception (Attempt " + attempts + "): " + e.getMessage());
                Thread.sleep(2000);
            }
        }

        if (!connected) {
            throw new RuntimeException("Failed to connect to device " + udid + " after 3 attempts. Output: " + output);
        }
        System.out.println("✅ Successfully connected to " + udid);
    }

    public static void verifyConnection() throws Exception {
        System.out.println("🔍 Verifying ADB Devices...");
        runBlockingCmd(getAdbCommand(), "devices", "-l");
    }

    public static void connectingdevice(String udid) throws Exception {
        System.out.println("🔍 Connecting to ADB Device: " + udid);
        runBlockingCmd(getAdbCommand(), "connect", udid);
    }

    public static void forceStop(String udid, String packageName) throws Exception {
        runBlockingCmd(getAdbCommand(), "-s", udid, "shell", "am", "force-stop", packageName);
    }

    public static void install(String udid, String apkPath) throws Exception {
        runBlockingCmd(getAdbCommand(), "-s", udid, "install", "-r", apkPath);
    }

    public static void uninstall(String udid, String packageName) throws Exception {
        runBlockingCmd(getAdbCommand(), "-s", udid, "uninstall", packageName);
    }
}
