package Runner;

import com.framework.core.*;
import com.framework.flows_Sanity.GrayTvKWFT;
import com.framework.listeners.RetryAnalyzer;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("GrayTV Android TV")
@Feature("Android TV Sanity")
@Owner("Automation Team")
public class GrayTvKWFTRunner {

    private String udid;
    // private String apkPath;
    // private String packageName;
    private GrayTvKWFT flow;

    /* ================= BEFORE CLASS ================= */

    @BeforeClass(alwaysRun = true)
    @Parameters({ "kwtxApkPath", "kwtxPackage" })
    public void setup(String apkPath, String packageName) throws Exception {

        String udid = DriverManager.getUdid();
        System.out.println("🚀 Setting up Runner for UDID: " + udid);

        // Ensure ADB is connected to the network device (crucial for Docker)
        if (udid != null && !udid.isEmpty()) {
            Appinstaller.connectingdevice(udid);
        }

        AppiumServerManager.startServer();
        Thread.sleep(5000);

        Appinstaller.forceStop(udid, packageName);
        Appinstaller.install(udid, apkPath);

        Allure.step("Install APK");
        Appinstaller.install(udid, apkPath);

        flow = new GrayTvKWFT();
    }

    /* ================= TEST CASES ================= */

    @Test(priority = 1, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Home_Sanity_KWTX() throws Exception {
        flow.HomeKWFT();
    }

    @Test(priority = 2, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void News_Sanity() throws Exception {
        flow.newsKWFT();
    }

    @Test(priority = 3, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Weather_Sanity() throws Exception {
        flow.WeatherKWFT();
    }

    @Test(priority = 4, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Sports_Sanity() throws Exception {
        flow.SportsKWFT();
    }

    @Test(priority = 5, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Guide_Sanity() throws Exception {
        flow.GuideKWFT();
    }

    @Test(priority = 6, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Library_Sanity() throws Exception {
        flow.LibraryKWFT();
    }

    @Test(priority = 7, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Settings_Sanity() throws Exception {
        flow.SettingsKWFT();
    }

    @Test(priority = 8, groups = { "sanity" }, retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    public void Search_Sanity() throws Exception {
        flow.SearchKWFT();
    }

    @Parameters({ "kwtxApkPath", "kwtxPackage" })
    @AfterSuite
    public void CLose(String apkPath, String packageName) throws Exception {
        String udid = DriverManager.getUdid();
        AppLauncher.closeApp();
    }

    /* ================= AFTER CLASS ================= */
    @Parameters({ "kwtxApkPath", "kwtxPackage" })
    @AfterClass(alwaysRun = true)
    public void teardown(String apkPath, String packageName) throws Exception {
        String udid = DriverManager.getUdid();

        Allure.step("Quit Driver");
        DriverManager.quitDriver();

        Allure.step("Uninstall App");
        Appinstaller.uninstall(udid, packageName);

        Allure.step("Stop Appium Server");
        AppiumServerManager.stopServer();
    }
}
