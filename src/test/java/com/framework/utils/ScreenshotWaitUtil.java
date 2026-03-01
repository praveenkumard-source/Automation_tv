package com.framework.utils;

import java.io.File;

public class ScreenshotWaitUtil {

    public static void waitForScreenshot(String folderPath, int timeoutSeconds) throws Exception {
        int waited = 0;
        while (waited < timeoutSeconds) {
            File folder = new File(folderPath);
            File[] files = folder.listFiles((d, n) -> n.endsWith(".png"));
            if (files != null && files.length > 0) {
                return;
            }
            Thread.sleep(500);
            waited++;
        }
        throw new RuntimeException("No screenshot found to upload");
    }
}
