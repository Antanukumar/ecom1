
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class AmazonTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void addIphoneToCartAndOpenCheckout() {
        driver.get("https://www.amazon.com/");
        dismissPopup();

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("twotabsearchtextbox")))
                .sendKeys("iPhone", Keys.ENTER);

        By firstProduct = By.cssSelector(
                "div[data-component-type='s-search-result'] h2 a");
        wait.until(ExpectedConditions.presenceOfElementLocated(firstProduct));

        applyMinimumPrice();

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();

        wait.until(d -> {
            for (String handle : d.getWindowHandles()) {
                d.switchTo().window(handle);
                String currentUrl = d.getCurrentUrl();
                Assert.assertNotNull(currentUrl);
                if (currentUrl.contains("/dp/")) {
                    return true;
                }
            }
            return false;
        });

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
        Assert.assertFalse(title.getText().isBlank(), "Product title is empty");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-button"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.id("sw-gtc"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.name("proceedToRetailCheckout")))
                .click();

        wait.until(d -> {
            String currentUrl = d.getCurrentUrl();
            Assert.assertNotNull(currentUrl);
            return currentUrl.contains("checkout")
                    || !d.findElements(By.id("paymentInformation_feature_div")).isEmpty();
        });

        List<WebElement> dropdowns =
                driver.findElements(By.cssSelector("span[id$='-announce']"));
        System.out.print("Dropdown count: " + dropdowns.size());
    }

    @Test
    public void screen() throws IOException {
        driver.get("https://www.amazon.com/");
        dismissPopup();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        File screenshot =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        Path screenshotFolder = Paths.get(
                System.getProperty("user.dir"), "screenshot1");
        Files.createDirectories(screenshotFolder);

        Path destination = screenshotFolder.resolve("amazon-homepage.png");
        Files.copy(screenshot.toPath(), destination,
                StandardCopyOption.REPLACE_EXISTING);

        System.out.print("Screenshot saved to: " + destination.toAbsolutePath());
    }

    private void dismissPopup() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[data-action-type='DISMISS']")))
                    .click();
        } catch (TimeoutException ignored) {
            // The popup may not appear.
        }
    }

    private void applyMinimumPrice() {
        List<WebElement> sliders = driver.findElements(
                By.cssSelector("input[id*='lower-bound-slider']"));

        if (sliders.isEmpty()) {
            System.out.print("No price slider, skipping filter.");
            return;
        }

        List<WebElement> submitButtons = driver.findElements(By.cssSelector(
                "input[aria-label*='Submit price range'], "
                        + "input[data-action='price-range-submit'], "
                        + "button[aria-label*='Submit price range']"));

        if (submitButtons.isEmpty()) {
            return;
        }

        WebElement submit = submitButtons.get(0);
        if (submit.isDisplayed() && submit.isEnabled()) {
            for (int i = 0; i < 10; i++) {
                sliders.get(0).sendKeys(Keys.ARROW_RIGHT);
            }
            submit.click();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (org.openqa.selenium.WebDriverException ignored) {
                // The browser may already have closed.
            }
            driver = null;
        }
    }
}
