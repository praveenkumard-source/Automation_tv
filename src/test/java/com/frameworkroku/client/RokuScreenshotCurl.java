package com.frameworkroku.client;

import java.io.File;
import java.util.concurrent.TimeUnit;

public class RokuScreenshotCurl {

    private static String ip;
    private static String username;
    private static String password;
    private static String folder;

    public static void init(String ipAddr, String user, String pass, String screenshotFolder) {
        ip = ipAddr;
        username = user;
        password = pass;
        folder = screenshotFolder.endsWith("\\") ? screenshotFolder : screenshotFolder + "\\";
        new File(folder).mkdirs();

        System.out.println("📸 Roku Screenshot initialized");
    }

    public static void takeScreenshot(String name) {
        try {
            triggerScreenshot();
            downloadScreenshot(name);
        } catch (Exception e) {
            System.err.println("⚠ Screenshot failed but test continues: " + name);
            e.printStackTrace();
        }
    }

    // STEP 1: Trigger Roku screenshot
    private static void triggerScreenshot() throws Exception {

        ProcessBuilder pb = new ProcessBuilder(
                "curl",
                "--digest",
                "-u", username + ":" + password,
                "-X", "POST",
                "-F", "passwd=" + password,
                "-F", "mysubmit=Screenshot",
                "http://" + ip + "/plugin_inspect"
        );

        Process p = pb.start();

        // ⏱ Prevent hanging
        if (!p.waitFor(8, TimeUnit.SECONDS)) {
            p.destroyForcibly();
            System.out.println("⚠ Screenshot trigger timeout");
        }

        // Roku needs time to write image
        Thread.sleep(1200);
    }

    // STEP 2: Download actual image
    private static void downloadScreenshot(String name) throws Exception {

        String output = folder + name + ".jpg";

        ProcessBuilder pb = new ProcessBuilder(
                "curl",
                "--digest",
                "-u", username + ":" + password,
                "http://" + ip + "/plugin_inspect/screenshot.jpg",
                "--output", output
        );

        Process p = pb.start();

        if (!p.waitFor(8, TimeUnit.SECONDS)) {
            p.destroyForcibly();
            System.out.println("⚠ Screenshot download timeout");
            return;
        }

        System.out.println("✅ Screenshot saved: " + output);
    }
}
