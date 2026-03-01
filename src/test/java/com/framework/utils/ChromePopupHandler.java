package com.framework.utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.awt.event.KeyEvent;

public class ChromePopupHandler {

    public static void handleChromeUploadPopup(WebDriver driver) throws Exception {

        Robot robot = new Robot();
        Thread.sleep(1000);   // Give Chrome popup time to appear

        // STEP 1 — Check if it's a JS alert (rare but safe check)
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
            System.out.println("JS alert accepted");
            return;
        } catch (Exception e) {
            System.out.println("Not a JS alert — Chrome native popup detected.");
        }

        // STEP 2 — Handle Chrome's native "Upload / Cancel" popup
        Thread.sleep(700);

        // Move focus from Cancel → Upload using SHIFT + TAB
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.keyPress(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_SHIFT);

        Thread.sleep(300);

        // Press Enter to click Upload
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        System.out.println("✔ Chrome popup handled — UPLOAD clicked!");
    }
}
