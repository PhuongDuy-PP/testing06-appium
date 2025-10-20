package com.example.myapplication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.Set;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DiagVnTest {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setup() throws Exception {
//        DesiredCapabilities caps = new DesiredCapabilities();
//        caps.setCapability("appium:automationName", "UiAutomator2");
//        caps.setCapability("appium:platformName", "Android");
//        caps.setCapability("appium:deviceName", "emulator-5554");
//        caps.setCapability("appium:appPackage", "com.android.chrome");
//        caps.setCapability("appium:appActivity", "com.google.android.apps.chrome.Main");
//        caps.setCapability("appium:chromedriverAutodownload", true);

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformVersion("16");

//       Mở Chrome
        options.setAppPackage("com.android.chrome");
        options.setAppActivity("com.google.android.apps.chrome.Main");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//        viết hàm vào Chrome app và mở web diag.vn

//        Step 1: handle page welcome chrome
//        //android.widget.Button[contains(@text(), 'Use without an account')]
        WebElement buttonWithoutAccount = driver.findElement(
                By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/signin_fre_dismiss_button\"]")
        );
        if (buttonWithoutAccount != null && buttonWithoutAccount.isDisplayed()){
            System.out.println("Da tim thay nut Use without an account");
            buttonWithoutAccount.click();
            System.out.println("Da click nut Use without an account");
            Thread.sleep(3000);
        }

//        Step 2: handle next page
        WebElement buttonGotIt = driver.findElement(
                By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/ack_button\"]")
        );

        if (buttonGotIt != null && buttonGotIt.isDisplayed()) {
            System.out.println("Da tim thay nut Got it");
            buttonGotIt.click();
            System.out.println("Da click vao button Got it");
            Thread.sleep(3000);
        }

//        Step 3: Nhập địa chỉ web vào ô search Chrome
        WebElement searchBox = driver.findElement(
                By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/search_box_text\"]")
        );

        if (searchBox != null && searchBox.isDisplayed()) {
            System.out.println("Da tim thay search box chrome");
            searchBox.click();
            System.out.println("Da click vao ô search");

//            Behavior:
//            - Sau khi click vao ô search chrome
//            => tìm ô chứa đường dẫn URL chủa chrome
//            => nhập URL web muốn test
//            => enter
            WebElement urlBar = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.id("com.android.chrome:id/url_bar")
                    )
            );
            urlBar.clear();
            urlBar.sendKeys("https://diag.vn");
            Thread.sleep(4000);
            driver.pressKey(new KeyEvent(AndroidKey.ENTER));
            Thread.sleep(4000);
        }
        Set<String> contexts = driver.getContextHandles();
        System.out.println(contexts);
        if(contexts.contains("WEBVIEW_chrome") || contexts.contains("CHROMIUM")) {
            driver.context("WEBVIEW_chrome");
        }
        Thread.sleep(4000);
    }

    @Test
    public void testCaseExample() throws Exception {
        Assert.assertEquals(4, 2+2);
//        Lay thong tin URL trang web muốn test
        String currentURL = driver.getCurrentUrl();
        System.out.println("CurrentURL la " + currentURL);
        Assert.assertEquals(currentURL, "https://diag.vn/");

        String pageTitle = driver.getTitle();
        System.out.println("Tieu de trang la "+ pageTitle);
        Assert.assertEquals(pageTitle, "Trung Tâm xét nghiệm uy tín - Diag");
    }



    @AfterTest
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}
