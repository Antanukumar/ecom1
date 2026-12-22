package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
                "div[data-component-type='s-search-result'] a h2, "
                        + "div[data-component-type='s-search-result'] h2 a");
        wait.until(ExpectedConditions.presenceOfElementLocated(firstProduct));

        applyMinimumPrice();

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();

        // Switch tabs if the product opened in a new one
        wait.until(d -> {
            if (d.getWindowHandles().size() > 1) return true;
            String currentUrl = d.getCurrentUrl();
            assert currentUrl != null;
            return currentUrl.contains("/dp/");
        });
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
        Assert.assertFalse(title.getText().isBlank(), "Product title is empty");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-button"))).click();

        // Open the cart, then checkout/payment selection without submitting an order.
        wait.until(ExpectedConditions.elementToBeClickable(By.id("sw-gtc"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.name("proceedToRetailCheckout")))
                .click();
        wait.until(d -> d.getCurrentUrl().contains("checkout")
                || !d.findElements(By.id("paymentInformation_feature_div")).isEmpty());

        List<WebElement> dropdowns =
                driver.findElements(By.cssSelector("span[id$='-announce']"));
        System.out.print("Dropdown count: " + dropdowns.size());
    }

    private void dismissPopup() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[data-action-type='DISMISS']")))
                    .click();
        } catch (TimeoutException ignored) {
            // Popup is optional
        }
    }

    private void applyMinimumPrice() {
        List<WebElement> sliders = driver.findElements(
                By.cssSelector("input[id*='lower-bound-slider']"));
        if (sliders.isEmpty()) {
            System.out.print("No price slider, skipping filter.");
            return;
        }
        for (int i = 0; i < 10; i++) {
            sliders.get(0).sendKeys(Keys.ARROW_RIGHT);
        }
        WebElement go = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[aria-label*='Submit price range']")));
        go.click();
        wait.until(ExpectedConditions.stalenessOf(go));



    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }



    }
}
