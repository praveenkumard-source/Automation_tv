package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;

public class CSVUploader {

    public static void uploadCSV(WebDriver driver, WebDriverWait wait, String csvFullPath) throws Exception {

        File csvFile = new File(csvFullPath);

        System.out.println("Looking for CSV at: " + csvFile.getAbsolutePath());

        if (!csvFile.exists()) {
            throw new RuntimeException("CSV file not found: " + csvFile.getAbsolutePath());
        }

        // Click CSV upload card (already verified by you)
        driver.findElement(By.xpath("(//div[@class='relative border border-dashed border-black/20 dark:border-white/20 rounded-lg p-8 md:p-10 flex flex-col items-center gap-3 bg-black/5 dark:bg-white/5 cursor-pointer hover:bg-black/10 dark:hover:bg-white/10 transition-colors shrink-0'])[1]")).click();

        Thread.sleep(1500); // wait for dialog

        // Copy CSV path
        StringSelection selection = new StringSelection(csvFile.getAbsolutePath());
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Robot robot = new Robot();
        robot.setAutoDelay(100);

        // Paste path
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        // Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        System.out.println("CSV upload triggered");
    }
}
