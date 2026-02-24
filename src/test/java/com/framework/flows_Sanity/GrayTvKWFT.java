package com.framework.flows_Sanity;

import com.framework.channel.Channel;
import com.framework.core.AppLauncher;
import com.framework.core.DriverManager;
import com.framework.listeners.RetryAnalyzer;
import com.framework.locators.AndroidTVLocators;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

//import static GrayTvKWFT.press;
//import static GrayTvKWFT.press;

public class GrayTvKWFT {
    private static void press(AndroidDriver driver, AndroidKey key, int times) {
        for (int i = 0; i < times; i++) {
            driver.pressKey(new KeyEvent(key));
        }
    }

    private static final Channel channel = Channel.KWTX;

    private static void attach(AndroidDriver driver, String name) throws Exception {

        File src = driver.getScreenshotAs(OutputType.FILE);

        Path destination = Path.of("C:\\GrayTV\\screenshots\\" + name + ".png");

        // overwrite if exists
        Files.copy(
                src.toPath(),
                destination,
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        Allure.addAttachment(
                name,
                new ByteArrayInputStream(
                        driver.getScreenshotAs(OutputType.BYTES)));
    }


    // ---------- SINGLE END-TO-END FLOW ----------

    public static void HomeKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        Allure.step("Validate Home CTA");
        WebElement cta = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(cta.isDisplayed(), "Home CTA not visible");

        Allure.step("Validate Home Logo");
        WebElement logo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.appLogo(channel)));
        Assert.assertTrue(logo.isDisplayed(), "Home logo not visible");

        attach(driver, "Home_Screen");

        Allure.step("Navigate down to content");
        press(driver, AndroidKey.DPAD_DOWN, 2);

        WebElement poster = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.poster(channel)));
        Assert.assertTrue(poster.isDisplayed(), "Home content not visible");

        attach(driver, "Home_Content");
AppLauncher.closeApp();
System.out.println("App closed");
    }

    public void newsKWFT() throws Exception {
        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        Allure.step("Validate Home CTA");
        WebElement cta = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(cta.isDisplayed(), "Home CTA not visible");

        Allure.step("Navigate to News menu");
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement newsMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.newsMenu()));
        Assert.assertTrue(newsMenu.isDisplayed(), "News menu not visible");

        Allure.step("Open News");
        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement Newscta = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(Newscta.isDisplayed(), "News CTA not visible");

        attach(driver, "News_Screen");

        Allure.step("Validate News content");
        press(driver, AndroidKey.DPAD_DOWN, 2);

        WebElement poster = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.poster(channel)));
        Assert.assertTrue(poster.isDisplayed(), "News content not visible");

        attach(driver, "News_Content");
        AppLauncher.closeApp();
    }

    public void WeatherKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        Allure.step("Validate Home CTA");
        WebElement cta = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(cta.isDisplayed(), "Home CTA not visible");

        Allure.step("Navigate & Validate Weather Screen");
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 2);

        WebElement weatherText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.weatherMenu()));
        Assert.assertTrue(weatherText.isDisplayed(), "❌ Weather menu not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement weatherCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(weatherCTA.isDisplayed(), "❌ Weather screen not loaded");

        attach(driver, "Weather_Screen");

        press(driver, AndroidKey.DPAD_DOWN, 2);

        WebElement weatherContent = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.poster(Channel.KWTX)));
        Assert.assertTrue(weatherContent.isDisplayed(), "❌ weather content is not avilable");

        attach(driver, "Weather_Screen_Content");
        AppLauncher.closeApp();
    }

    public void SportsKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        Allure.step("Validate Home CTA");
        WebElement cta = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(cta.isDisplayed(), "Home CTA not visible");

        Allure.step("Navigate & Validate Sports Screen");
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 3);

        WebElement sportsText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.sportsMenu()));
        Assert.assertTrue(sportsText.isDisplayed(), "❌ Sports menu not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement sportsCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(sportsCTA.isDisplayed(), "❌ Sports screen not loaded");
        attach(driver, "Sports_Screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement sportsContent = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.poster(Channel.KWTX)));
        Assert.assertTrue(sportsContent.isDisplayed(), "❌ Sports content is not available");
        attach(driver, "Sports_Screen_Content");
        AppLauncher.closeApp();
    }

    public void GuideKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement homeCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(homeCTA.isDisplayed(), "❌ Home CTA not visible");

        Allure.step("Navigate & Validate Guide Screen");

        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 4);

        WebElement guideText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.guideMenu()));
        Assert.assertTrue(guideText.isDisplayed(), "❌ Guide menu not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(5000);
        attach(driver, "Guide_Screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement watchNow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.watchNow()));
        Assert.assertTrue(watchNow.isDisplayed(), "❌ Guide watchnow menu not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        Thread.sleep(2000);
        press(driver, AndroidKey.DPAD_DOWN, 1);

        /* ================= PLAYER CONTROLS ================= */
        Allure.step("Validate Player Controls");

        WebElement playPauseBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.playPause(Channel.KWTX)));
        Assert.assertTrue(playPauseBtn.isDisplayed(), "❌ Play/Pause not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        attach(driver, "Guide_Playback");
        AppLauncher.closeApp();

    }

    public void LibraryKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement homeCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(homeCTA.isDisplayed(), "❌ Home CTA not visible");

        /* ================= LIBRARY ================= */
        Allure.step("Navigate & Validate Library");

        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 5);

        WebElement libraryIcon = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.libraryIcon(Channel.KWTX)));
        Assert.assertTrue(libraryIcon.isDisplayed(), "❌ Library icon not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement signInBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.signInButton(Channel.KWTX)));
        Assert.assertTrue(signInBtn.isDisplayed(), "❌ Sign In not visible");

        attach(driver, "Library_SignIn");
        AppLauncher.closeApp();
    }

    public void SettingsKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Allure.step("Navigate & Validate Settings Screen");

        WebElement homeCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(homeCTA.isDisplayed(), "❌ Home CTA not visible");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_DOWN, 6);

        WebElement settingsText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.settingsMenu()));
        Assert.assertTrue(settingsText.isDisplayed(), "❌ Settings menu not visible");

        attach(driver, "SideNavSettings_screen");
        press(driver, AndroidKey.DPAD_CENTER, 1);

        WebElement helpSupport = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.helpSupport()));
        Assert.assertTrue(helpSupport.isDisplayed(), "❌ Help & Support not visible");

        attach(driver, "SettingsHelp&Support_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement privacyPref = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.privacyPreference()));
        Assert.assertTrue(privacyPref.isDisplayed(), "❌ Privacy Preference not visible");

        attach(driver, "SettingsPrivacyPreference_screen");

        /* ---------- CONFIRM / ALLOW ---------- */
        press(driver, AndroidKey.DPAD_RIGHT, 2);
        attach(driver, "Settings_Confirm_My_choices_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        attach(driver, "Settings_AllowAll_screen");

        press(driver, AndroidKey.DPAD_LEFT, 2);
        press(driver, AndroidKey.DPAD_UP, 1);

        WebElement backBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.backButton()));
        Assert.assertTrue(backBtn.isDisplayed(), "❌ Back button not visible");

        press(driver, AndroidKey.DPAD_CENTER, 1);

        /* ---------- PRIVACY / TERMS ---------- */
        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement privacyPolicy = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.privacyPolicy()));
        Assert.assertTrue(privacyPolicy.isDisplayed(), "❌ Privacy Policy not visible");

        attach(driver, "Settings_Privacy_Policy_screen");

        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement termsOfUse = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.termsOfUse()));
        Assert.assertTrue(termsOfUse.isDisplayed(), "❌ Terms of Use not visible");

        attach(driver, "Settings_Terms_of_Use_screen");

        /* ---------- SIGN IN ---------- */
        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement signIn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.settingsSignIn()));
        Assert.assertTrue(signIn.isDisplayed(), "❌ Sign In not visible");

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);

        Thread.sleep(4000);
        attach(driver, "Settings_Sign_In_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        /* ---------- EXIT APP ---------- */
        press(driver, AndroidKey.DPAD_DOWN, 1);

        WebElement exitAppText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.exitApp()));
        Assert.assertTrue(exitAppText.isDisplayed(), "❌ Exit App not visible");

        attach(driver, "Settings_Exit_App_screen");

        press(driver, AndroidKey.DPAD_RIGHT, 1);
        press(driver, AndroidKey.DPAD_CENTER, 1);
        attach(driver, "Settings_Exit_App_No_screen");

        press(driver, AndroidKey.DPAD_RIGHT, 1);

        WebElement yesBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AndroidTVLocators.exitYesButton()));
        Assert.assertTrue(yesBtn.isDisplayed(), "❌ 'Yes' button not visible");

        attach(driver, "Settings_Exit_App_Yes_screen");

        press(driver, AndroidKey.DPAD_CENTER, 1);
        press(driver, AndroidKey.DPAD_LEFT, 2);
        AppLauncher.closeApp();
    }

    public void SearchKWFT() throws Exception {

        Allure.step("Launch Application");
        AppLauncher.launchApp();
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement homeCTA = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AndroidTVLocators.heroCTA()));
        Assert.assertTrue(homeCTA.isDisplayed(), "❌ Home CTA not visible");

        Allure.step("Navigate & Validate Search");

        press(driver, AndroidKey.DPAD_DOWN, 1);
        press(driver, AndroidKey.DPAD_LEFT, 1);
        press(driver, AndroidKey.DPAD_UP, 1);

    WebElement searchMenu = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    AndroidTVLocators.searchMenu(Channel.KWTX)
            )
    );
Assert.assertTrue(searchMenu.isDisplayed(),"❌ Search not visible");

    attach(driver, "Search_Menu");

Thread.sleep(2000);

    press(driver, AndroidKey.DPAD_CENTER, 1);
        attach(driver, "Search_Screen");
    /* -------- Keyboard navigation (unchanged) -------- */
    press(driver, AndroidKey.DPAD_CENTER, 1);

    press(driver, AndroidKey.DPAD_RIGHT, 1);

    press(driver, AndroidKey.DPAD_CENTER, 1);

    press(driver, AndroidKey.DPAD_RIGHT, 1);

    press(driver, AndroidKey.DPAD_CENTER, 1);

    press(driver, AndroidKey.DPAD_RIGHT, 4);

    /* -------- Search Result Content -------- */
    WebElement content = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    AndroidTVLocators.searchContent(Channel.KWTX)
            )
    );
Assert.assertTrue(content.isDisplayed(),"❌ Content not found");

    press(driver, AndroidKey.DPAD_CENTER, 1);

    WebElement searchWatchNow = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    AndroidTVLocators.watchNow()
            )
    );
Assert.assertTrue(searchWatchNow.isDisplayed(),"❌ Search watchnow menu not visible");

    press(driver, AndroidKey.DPAD_CENTER, 1);
Thread.sleep(5000);

    press(driver, AndroidKey.DPAD_DOWN, 1);

    /* -------- Player Controls -------- */
    WebElement playPause = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    AndroidTVLocators.playPause(Channel.KWTX)
            )
    );
Assert.assertTrue(playPause.isDisplayed(),"❌ Player control not visible");

    attach(driver, "Playback");
        AppLauncher.closeApp();
}
        /* ================= CLOSE APP ================= */

}


