package com.framework.flows;

import com.framework.channel.Channel;
import com.framework.core.AppLauncher;
import com.framework.core.FireTVDriverManager;
import com.framework.locators.AndroidTVLocators;
import com.framework.utils.ScreenshotUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class GrayTvFireTvWANFSanity {

    /* ================= COMMON HELPERS ================= */
    private static final Channel channel = Channel.WANF;
    private static void press(AndroidDriver driver, AndroidKey key, int times) {
        for (int i = 0; i < times; i++) {
            driver.pressKey(new KeyEvent(key));
        }
    }

    private static void capture(AndroidDriver driver, String name) throws Exception {
        String folder = "C:\\GrayTV\\screenshots-firetvWANF\\";
        new File(folder).mkdirs();
        ScreenshotUtil.takeScreenshot(driver, folder + name + ".png");
    }

    /* ================= HOME ================= */

    public static void home() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        capture(driver, "Home");

        press(driver, AndroidKey.DPAD_DOWN, 3);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.poster(channel)));

        capture(driver, "Home_Top_News");

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }

    /* ================= NEWS ================= */

    public static void news() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.newsMenu()));

        capture(driver, "SideNav_News");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        capture(driver, "News_Screen");

        press(driver, AndroidKey.DPAD_DOWN, 2);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.poster(channel)));

        capture(driver, "NewsTopStory_screen");
        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }

    /* ================= WEATHER ================= */

    public static void weather() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 2);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.weatherMenu()));

        capture(driver, "SideNavWeather_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        capture(driver, "Weather_Screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        capture(driver, "TopWeather_screen");

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }

    /* ================= SPORTS ================= */

    public static void sports() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 3);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.sportsMenu()));

        capture(driver, "SideNavSports_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.heroCTA()));

        capture(driver, "Sports_Screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        capture(driver, "Day_screen");

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }

    /* ================= SEARCH ================= */

    public static void search() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_UP, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.searchMenu(channel)));

        capture(driver, "SideNavSearch_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.searchContent(channel)));

        capture(driver, "Search_screen");
        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        capture(driver, "SearchContent_screen");
        press(driver, AndroidKey.DPAD_RIGHT, 5);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"Channel\")")
        ));
        capture(driver, "SearchCatogrychange_screen");
        press(driver, AndroidKey.DPAD_DOWN, 2);
        capture(driver, "MidScreen_screen");
        press(driver, AndroidKey.DPAD_DOWN, 7);
        capture(driver, "SearchEnd_screen");

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }

    /* ================= GUIDE ================= */

    public static void guide() throws Exception {

        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 4);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.guideMenu()));

        capture(driver, "SideNavGuide_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        Thread.sleep(5000);
        capture(driver, "Guide_screen");

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }
    public static void detailScreen() throws Exception {

        // ---------- LAUNCH ----------
        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        /* ================= HOME VALIDATION ================= */

        /* ---------- HOME SCREEN ---------- */
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()
        ));
        capture(driver, "Home_Screen");

        /* ---------- NAVIGATE TO DETAIL PAGE ---------- */
        // Focus on Hero tile and open detail page
        press(driver, AndroidKey.DPAD_CENTER, 1);

        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(3000);
        capture(driver, "Detail_screen");

        /* ---------- DETAIL TITLE & METADATA ---------- */
        press(driver, AndroidKey.DPAD_DOWN, 2);
        capture(driver, "DetailPageMoreinfo_tv");

        press(driver, AndroidKey.DPAD_RIGHT, 1);

        capture(driver, "DetailPageMoreLikethis_tv");


        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }


    /* ================= SETTINGS ================= */

    public static void settings() throws Exception {

        // ---------- LAUNCH ----------
        AppLauncher.launchFireTVAppWANF();
        AndroidDriver driver = FireTVDriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        // Ensure app is on Home
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.heroCTA()
        ));

        press(driver, AndroidKey.DPAD_DOWN, 1);
        /* ================= SIDE NAV → SETTINGS ================= */

        press(driver, AndroidKey.DPAD_LEFT, 2);
        press(driver, AndroidKey.DPAD_DOWN, 6);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.settingsMenu()
        ));
        capture(driver, "SideNavSettings_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        /* ================= HELP & SUPPORT ================= */

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.helpSupport()
        ));
        capture(driver, "SettingsHelp&Support_screen");

        /* ================= PRIVACY PREFERENCE CENTER ================= */

        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.privacyPreference()
        ));
        capture(driver, "SettingsPrivacyPreference_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        /* ================= CONFIRM MY CHOICES ================= */

        press(driver, AndroidKey.DPAD_RIGHT, 2);
        capture(driver, "Settings_Confirm_My_choices_screen");

        /* ================= ALLOW ALL ================= */

        press(driver, AndroidKey.DPAD_DOWN, 1);
        capture(driver, "Settings_AllowAll_screen");

        /* ================= BACK TO PRIVACY CENTER ================= */

        press(driver, AndroidKey.DPAD_LEFT, 2);
        press(driver, AndroidKey.DPAD_UP, 1);

        wait.until(ExpectedConditions.elementToBeClickable(
                AndroidTVLocators.backButton()
        ));
        press(driver, AndroidKey.DPAD_CENTER, 1);

        /* ================= PRIVACY POLICY ================= */

        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.privacyPolicy()
        ));
        capture(driver, "Settings_Privacy_Policy_screen");

        /* ================= TERMS OF USE ================= */

        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.termsOfUse()
        ));
        capture(driver, "Settings_Terms_of_Use_screen");

        /* ================= SIGN IN ================= */

        press(driver, AndroidKey.DPAD_DOWN, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.settingsSignIn()
        ));

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        Thread.sleep(4000);
        capture(driver, "Settings_Sign_In_screen");

        /* ================= EXIT APP ================= */

        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_UP, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_DOWN, 4);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.exitApp()
        ));
        capture(driver, "Settings_Exit_App_screen");

        /* ================= EXIT → NO ================= */

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AndroidTVLocators.exitYesButton()
        ));
        capture(driver, "Settings_Exit_App_No_screen");

        /* ================= EXIT → YES ================= */

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/btnYes\")"
                )
        ));
        capture(driver, "Settings_Exit_App_Yes_screen");

        /* ================= CLOSE ================= */

        AppLauncher.closeFireTVAppWANF();
        FireTVDriverManager.quitDriver();
    }
}