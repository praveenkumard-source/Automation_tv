package com.framework.flows;

import com.framework.channel.Channel;
import com.framework.core.AppLauncher;
import com.framework.core.DriverManager;
import com.framework.locators.AndroidTVLocators;
import com.framework.utils.ScreenshotUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.File;
import java.time.Duration;

public class GrayTVAutomation {

    // ---------- COMMON HELPERS ----------
    private static final Channel channel = Channel.KWTX;
    private static void press(AndroidDriver driver, AndroidKey key, int times) {
        for (int i = 0; i < times; i++) {
            driver.pressKey(new KeyEvent(key));
        }
    }

    private static String take(AndroidDriver driver, String name) throws Exception {
//        String folder = "C:\\GrayTV\\screenshots\\";
        String folder = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator;
        new File(folder).mkdirs();
        String path = folder + name + ".png";
        ScreenshotUtil.takeScreenshot(driver, path);
        return path;
    }

    // ---------- HOME + LIVE ----------

    public static String homeScreen() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/btn_hero_cta\").clickable(true)"
                )
        ));

        take(driver, "home_screen");

        press(driver, AndroidKey.DPAD_DOWN, 3);

        wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/txtHeaderTitle\")"
                )
        ));

        take(driver, "Top_News");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "home_screen.png";
    }

    // ---------- NEWS ----------

    public static String NewsScreen() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.newsMenu()));


        take(driver, "SideNavNews_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        take(driver, "News_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.poster(channel)));


        take(driver, "NewsTopStory_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "News_screen.png";
    }

    // ---------- Weather ----------

    public static String Weather() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 2);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.weatherMenu()));

        take(driver, "SideNavWeather_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        take(driver, "Weather_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        take(driver, "TopWeather_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "Weather_screen.png";
    }

    // ---------- SPORTS ----------

    public static String Sports() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 3);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.sportsMenu()));


        take(driver, "SideNavSports_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        take(driver, "Sports_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        take(driver, "Day_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "Sports_screen.png";
    }

    // ---------- SEARCH ----------

    public static String Search() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_UP, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.searchMenu(channel)));

        take(driver, "SideNavSearch_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.searchContent(channel)));


        take(driver, "Search_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        take(driver, "SearchContent_screen");

        press(driver, AndroidKey.DPAD_RIGHT, 5);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Channel\")")
        ));

        take(driver, "SearchCatogrychange_screen");

        press(driver, AndroidKey.DPAD_DOWN, 2);
        take(driver, "MidScreen_screen");

        press(driver, AndroidKey.DPAD_DOWN, 7);
        take(driver, "SearchEnd_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "Search_screen.png";
    }

    // ---------- GUIDE ----------

    public static String Guide() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 4);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.guideMenu()));

        take(driver, "SideNavGuide_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(5000);
        take(driver, "Guide_screen");
        press(driver, AndroidKey.DPAD_CENTER, 1);
        WebElement watchNowCTA = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/btnWatchNow\")"
                )
        ));
      take(driver, "GuideWatchNow_screen");
        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(5000);
        press(driver, AndroidKey.DPAD_DOWN, 1);
        WebElement playPauseBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/ic_play_pause\")"
                )
        ));
//        Assert.assertTrue(playPauseBtn.isDisplayed(), "❌ Play/Pause not visible");
          take(driver, "GuideChannelPlayer_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "Guide_screen.png";
    }

    // ---------- DETAIL ----------

    public static String DetailScreen() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(3000);

        take(driver, "Detail_screen");

        press(driver, AndroidKey.DPAD_DOWN, 2);
        take(driver, "DetailPageMoreinfo_tv");

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        take(driver, "DetailPageMoreLikethis_tv");

        AppLauncher.closeApp();
        DriverManager.quitDriver();
        return "Detail_screen.png";
    }
    public static String SettingsScreen() throws Exception {

        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()
        ));
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 2);
        press(driver, AndroidKey.DPAD_DOWN, 6);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.settingsMenu()
        ));
        take(driver, "SideNavSettings_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        // Help & Support
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.helpSupport()
        ));
        take(driver, "SettingsHelp&Support_screen");

        // Privacy Preference Center
        press(driver, AndroidKey.DPAD_DOWN, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.privacyPreference()
        ));
        take(driver, "SettingsPrivacyPreference_screen");

        // Confirm My Choices
        press(driver, AndroidKey.DPAD_RIGHT, 2);
        take(driver, "Settings_Confirm_My_choices_screen");

        // Allow All
        press(driver, AndroidKey.DPAD_DOWN, 1);
        take(driver, "Settings_AllowAll_screen");

        // Back to Preference Center
        press(driver, AndroidKey.DPAD_LEFT, 2);
        press(driver, AndroidKey.DPAD_UP, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.backButton()
        ));
        press(driver, AndroidKey.DPAD_CENTER, 1);

        // Privacy Policy
        press(driver, AndroidKey.DPAD_DOWN, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.privacyPolicy()
        ));
        take(driver, "Settings_Privacy_Policy_screen");

        // Terms of Use
        press(driver, AndroidKey.DPAD_DOWN, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.settingsSignIn()
        ));
        take(driver, "Settings_Terms_of_Use_screen");

        // Sign In
        press(driver, AndroidKey.DPAD_DOWN, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.settingsSignIn()
        ));

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        Thread.sleep(4000);
        take(driver, "Settings_Sign_In_screen");

        // Exit App
        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_UP, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_DOWN, 4);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.exitApp()
        ));
        take(driver, "Settings_Exit_App_screen");

        // Exit App → No
        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.exitYesButton()
        ));
        take(driver, "Settings_Exit_App_No_screen");

        // Exit App → Yes
        press(driver, AndroidKey.DPAD_RIGHT, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/btnYes\")"
                )
        ));
        take(driver, "Settings_Exit_App_Yes_screen");

        AppLauncher.closeApp();
        DriverManager.quitDriver();

        return "SettingsHelp&Support_screen.png";

    }

}
