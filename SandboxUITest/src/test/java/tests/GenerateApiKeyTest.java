package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.DeveloperPortalPage;

public class GenerateApiKeyTest {

    WebDriver driver;
    DeveloperPortalPage page;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Replace with actual portal URL
        driver.get("https://your-sandbox-url.com/dashboard");

        page = new DeveloperPortalPage(driver);
    }

    @Test
    public void verifyApiKeyMasking() {

        page.clickGenerateKey();

        String plainKey = page.getApiKey();

        Assert.assertTrue(
                plainKey.startsWith("sk_test_"),
                "Plain API key is not displayed."
        );

        new WebDriverWait(driver, Duration.ofSeconds(12))
                .until(d -> page.getApiKey().contains("****"));

        String maskedKey = page.getApiKey();

        Assert.assertTrue(
                maskedKey.contains("****"),
                "API key was not masked after 10 seconds."
        );
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}