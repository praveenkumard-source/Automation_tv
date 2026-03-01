package com.framework.core;

import java.net.Socket;
import com.framework.config.ConfigLoader;

public class AppiumServerManager {

    private static Process appiumProcess;

    // Check if Appium is already running on a specific port
    private static boolean isPortInUse(int port) {
        try (Socket socket = new Socket("127.0.0.1", port)) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void startServer() {
        System.out.println("⚠️ Starting Local Appium Server is disabled in Remote Architecture.");
        System.out.println("⚠️ Please ensure the remote Appium server is running and accessible at: " + ConfigLoader.get("APPIUM_URL"));
    }



    // Stop Appium server
    public static void stopServer() {
        try {
            if (appiumProcess != null) {
                appiumProcess.destroy();
                System.out.println("Appium server stopped.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
