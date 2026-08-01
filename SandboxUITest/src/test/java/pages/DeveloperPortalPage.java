package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DeveloperPortalPage {

    WebDriver driver;

    public DeveloperPortalPage(WebDriver driver) {
        this.driver = driver;
    }

    By generateKeyButton = By.id("generateKey");

    By apiKeyText = By.id("apiKey");

    public void clickGenerateKey() {
        driver.findElement(generateKeyButton).click();
    }

    public String getApiKey() {
        return driver.findElement(apiKeyText).getText();
    }

}