package Runner;

import com.frameworkroku.client.RokuClient;
import com.frameworkroku.client.RokuScreenshotCurl;
import com.frameworkroku.flows.RokuGrayAutomation;

import com.framework.utils.ChromePopupHandler;
import com.framework.utils.FileUploader;
import com.framework.utils.CSVUploader;
import com.framework.utils.ScreenshotCleanupUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.*;

import java.time.Duration;

public class CompareRokuApp {

    public static WebDriver driver;
    public static WebDriverWait wait;

    private static final String SCREENSHOT_FOLDER = "C:\\GrayTV\\screenshotsRoku";

    private RokuGrayAutomation rokuFlow;

    @BeforeClass
    public void setup() {

        // ---------- WEB ----------
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://compareuifrontend-production.up.railway.app/");
        System.out.println("Website launched");

        // ---------- ROKU ----------
        RokuScreenshotCurl.init(
                "192.168.200.167",   // Roku IP
                "rokudev",           // Roku username
                "0000",              // Dev password
                SCREENSHOT_FOLDER
        );

        RokuClient roku = new RokuClient("192.168.200.167");
        rokuFlow = new RokuGrayAutomation(roku);
    }

    @Test(priority = 0)
    public void captureRokuScreens() {
        System.out.println("📸 Capturing Roku screenshots");
        rokuFlow.execute();
    }

    @Test(priority = 1)
    public void uploadScreenshotsAndCSV() throws Exception {

        driver.navigate().refresh();
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class,'cursor-pointer')]")
        ));

        // Upload screenshots
        FileUploader.uploadFromFolder(driver, wait, SCREENSHOT_FOLDER);
        ChromePopupHandler.handleChromeUploadPopup(driver);

        // CSV (SAME AS TV – resource based)
        String csvPath = new java.io.File(
                CompareApp.class.getClassLoader()
                        .getResource("figma_mapping.csv")
                        .toURI()
        ).getAbsolutePath();

        CSVUploader.uploadCSV(driver, wait, csvPath);
        ChromePopupHandler.handleChromeUploadPopup(driver);

        // Compare
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'bg-black') or contains(@class,'bg-white')]")
        )).click();

        ScreenshotCleanupUtil.deleteAllScreenshots(SCREENSHOT_FOLDER);
    }

    @AfterClass
    public void teardown() {
        driver.quit();
        System.out.println("Cleanup completed");
    }
}
