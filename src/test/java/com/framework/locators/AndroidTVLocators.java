package com.framework.locators;

import com.framework.channel.Channel;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class AndroidTVLocators {

    /* ================= COMMON ================= */

    public static By heroCTA() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceIdMatches(\".*:id/btn_hero_cta\")");
    }

    public static By appLogo(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"" + channel.pkg() + ":id/imgNavAppLogo\")");
    }

    public static By poster(Channel channel) {
        return By.xpath("//android.widget.ImageView[@resource-id=\""
                + channel.pkg() + ":id/imgPoster\"]");
    }

    /* ================= SIDE MENU ================= */

    public static By newsMenu() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().textMatches(\".*News.*\")");
    }

    public static By weatherMenu() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Weather\")");
    }

    public static By sportsMenu() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Sports\")");
    }

    public static By guideMenu() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Guide\")");
    }

    public static By settingsMenu() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Settings\")");
    }

    public static By searchMenu(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                        + channel.pkg() + ":id/tvItemName\").text(\"Search\")");
    }

    /* ================= PLAYER ================= */

    public static By watchNow() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Watch Now\")");
    }

    public static By playPause(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                        + channel.pkg() + ":id/ic_play_pause\")");
    }

    /* ================= LIBRARY ================= */

    public static By libraryIcon(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                        + channel.pkg() + ":id/ibItemIcon\").instance(5)");
    }

    public static By signInButton(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                        + channel.pkg() + ":id/btn_sign_in\")");
    }

    /* ================= SETTINGS ================= */

    public static By helpSupport() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceIdMatches(\".*:id/tvSupport\")");
    }

    public static By privacyPreference() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"Privacy Preference\")");
    }

    public static By backButton() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().descriptionContains(\"Back\")");
    }

    public static By privacyPolicy() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Privacy Policy\")");
    }

    public static By termsOfUse() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Terms of Use\")");
    }

    public static By settingsSignIn() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Sign In\")");
    }

    public static By exitApp() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Exit App\")");
    }

    public static By exitYesButton() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceIdMatches(\".*:id/btnYes\")");
    }

    /* ================= SEARCH ================= */

    public static By searchContent(Channel channel) {
        return By.xpath(
                "(//android.view.ViewGroup[@resource-id=\""
                        + channel.pkg() + ":id/mainResourceRoot\"])[1]");
    }

    /* ================= DETAIL PAGE ================= */

    public static By detailWatchNow() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().textMatches(\".*(Watch Now|Play).*\")");
    }

    public static By detailMoreInfoCTA() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"More Info\")");
    }

    public static By detailTitle(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                        + channel.pkg() + ":id/tvTitle\")");
    }

    public static By detailMetaInfo(Channel channel) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceIdMatches(\""
                        + channel.pkg() + ":id/tvMeta.*\")");
    }

    public static By detailSection(String sectionName) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + sectionName + "\")");
    }

    public static By detailBackButton() {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().descriptionContains(\"Back\")");
    }
}
