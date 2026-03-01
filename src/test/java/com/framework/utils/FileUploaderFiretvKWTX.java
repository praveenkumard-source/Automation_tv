package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class FileUploaderFiretvKWTX {

    public static void uploadFromFolderFireTVKWTX(WebDriver driver, WebDriverWait wait, String folderPath) throws Exception {


        ScreenshotWaitUtil.waitForScreenshot(folderPath, 10);

        WebElement TVProject = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[normalize-space()='FireTvKWTX']")));
        TVProject.click();

        WebElement browseFolder = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@class='flex items-center gap-[11px] text-[18px] text-white hover:opacity-80 transition-opacity']")));

        browseFolder.click();

        Thread.sleep(1200);

        Robot robot = new Robot();


        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_A);
        robot.keyRelease(KeyEvent.VK_A);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        robot.keyPress(KeyEvent.VK_DELETE);
        robot.keyRelease(KeyEvent.VK_DELETE);

        Thread.sleep(500);


        StringSelection selection = new StringSelection(folderPath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        Thread.sleep(500);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        Thread.sleep(800);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        System.out.println("Folder uploaded correctly");
    }
}
