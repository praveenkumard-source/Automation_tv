package com.frameworkroku.flows;

import com.frameworkroku.client.RokuClient;
import com.frameworkroku.client.RokuScreenshotCurl;
import com.frameworkroku.client.RokuWait;

public class RokuGrayAutomation {

    private final RokuClient roku;

    public RokuGrayAutomation(RokuClient roku) {
        this.roku = roku;
    }

    private void press(String key, int times) {
        roku.press(key, times);
    }

    private void snap(String name) {
        RokuScreenshotCurl.takeScreenshot(name);
    }

    public void execute() {

        RokuWait.hardWait(5);
        snap("home_screen");

        press("Down", 3);
        RokuWait.hardWait(2);
        snap("Top_News");

        press("Left", 1);
        press("Down", 1);
        RokuWait.hardWait(2);
        snap("SideNavNews_screen");

        press("Select", 1);
        RokuWait.hardWait(3);
        snap("News_screen");

        press("Down", 1);
        RokuWait.hardWait(2);
        snap("NewsTopStory_screen");
    }
}
