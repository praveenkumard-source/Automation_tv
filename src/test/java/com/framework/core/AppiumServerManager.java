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

    // Start Appium Server (Optimized + Fast)
    public static void startServer() {
        try {
            String appiumUrl = ConfigLoader.get("APPIUM_URL");
            if (appiumUrl == null || appiumUrl.trim().isEmpty()) {
                appiumUrl = "http://127.0.0.1:4723";
            }

            if (!appiumUrl.contains("127.0.0.1") && !appiumUrl.contains("localhost")) {
                System.out.println("Using remote Appium server: " + appiumUrl + ". Skipping local start.");
                return;
            }

            if (isPortInUse(4723)) {
                System.out.println("Appium already running on port 4723");
                return;
            }

            System.out.println("Launching Appium from local node_modules...");

            // Determine OS and paths
            String userDir = System.getProperty("user.dir");
            boolean isWindows = System.getProperty("os.name").toLowerCase().contains("win");
            
            // Path to local appium in web-trigger/node_modules
            // We target the main.js entry point to run it with 'node'
            String configJsPath = ConfigLoader.get("APPIUM_JS_PATH");
            String appiumJsPath = !configJsPath.isEmpty() ? configJsPath : userDir + "/web-trigger/node_modules/appium/build/lib/main.js";
            
            ProcessBuilder builder;
            
            if (isWindows) {
                builder = new ProcessBuilder("cmd.exe", "/c", "node \"" + appiumJsPath + "\" -p 4723 --base-path /");
            } else {
                // Mac/Linux: Use 'node' directly. Assumes 'node' is in PATH.
                // If not, might need to use absolute path to node or rely on shell
                builder = new ProcessBuilder("node", appiumJsPath, "-p", "4723", "--base-path", "/");
            }

            // Ensure ANDROID_HOME is set
            if (!isWindows) {
                String androidHome = ConfigLoader.get("ANDROID_HOME");
                if (androidHome.isEmpty()) {
                    androidHome = System.getenv("ANDROID_HOME");
                }
                if (androidHome == null || androidHome.isEmpty()) {
                     // Default for Mac only if not in Docker/Linux
                     String os = System.getProperty("os.name").toLowerCase();
                     if (os.contains("mac")) {
                        androidHome = System.getProperty("user.home") + "/Library/Android/sdk";
                     } else {
                        // In Docker/Linux, we might not have a full SDK, but Appium needs SOMETHING.
                        // If 'adb' is in PATH, we can try to point it there or leave it empty 
                        // and let Appium find 'adb' from PATH.
                        androidHome = "/usr/lib/android-sdk"; // Common linux path or valid dummy
                     }
                }
                
                if (androidHome != null && !androidHome.isEmpty()) {
                    builder.environment().put("ANDROID_HOME", androidHome);
                    builder.environment().put("ANDROID_SDK_ROOT", androidHome);
                    
                    String currentPath = builder.environment().getOrDefault("PATH", "");
                    builder.environment().put("PATH", currentPath + ":" + androidHome + "/platform-tools");
                }
            }

            builder.redirectErrorStream(true);
            builder.redirectOutput(ProcessBuilder.Redirect.INHERIT); // Show appium logs in console
            appiumProcess = builder.start();

            System.out.println("Appium process started (in background)");

            // Give it a moment to initialize
            Thread.sleep(3000); 

        } catch (Exception e) {
            System.out.println("Failed to launch Appium");
            e.printStackTrace();
        }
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
