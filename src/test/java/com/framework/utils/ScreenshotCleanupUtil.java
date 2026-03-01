package com.framework.utils;

import java.io.File;

public class ScreenshotCleanupUtil {

    public static void deleteAllScreenshots(String folderPath) {

        File folder = new File(folderPath);

        if (!folder.exists() || !folder.isDirectory()) {
            return;
        }

        File[] files = folder.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".png")
        );

        if (files != null) {
            for (File file : files) {
                if (file.delete()) {
                    System.out.println("🗑 Deleted screenshot: " + file.getName());
                }
            }
        }
    }
}
