package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Amazon {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private Amazon() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public static void main(String[] args) {
        Amazon app = new Amazon();
        try {
            app.addIphoneToCartAndOpenCheckout();
        } finally {
            app.driver.quit();
        }
    }

    private void addIphoneToCartAndOpenCheckout() {
        driver.get("https://www.amazon.com/");
        dismissPopup();

        wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")))
                .sendKeys("iPhone", Keys.ENTER);

        By firstProduct = By.cssSelector(
                "div[data-component-type='s-search-result'] h2 a");
        wait.until(ExpectedConditions.presenceOfElementLocated(firstProduct));

        applyMinimumPrice();
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();

        wait.until(d -> d.getWindowHandles().size() > 1
                || d.getCurrentUrl().contains("/dp/"));
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            if (driver.getCurrentUrl().contains("/dp/")) {
                break;
            }
        }

        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("productTitle")));
        if (title.getText().isBlank()) {
            throw new IllegalStateException("Product title is empty");
        }

        WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-button")));
        addToCart.click();

        // Open the cart, then proceed to checkout/payment selection without placing an order.
        WebElement goToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("sw-gtc")));
        goToCart.click();
        WebElement proceedToCheckout = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("proceedToRetailCheckout")));
        proceedToCheckout.click();
        wait.until(d -> d.getCurrentUrl().contains("checkout")
                || !d.findElements(By.id("paymentInformation_feature_div")).isEmpty());

        List<WebElement> dropdowns =
                driver.findElements(By.cssSelector("span[id$='-announce']"));
        System.out.println("Dropdown count: " + dropdowns.size());
    }

    private void dismissPopup() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[data-action-type='DISMISS']")))
                    .click();
        } catch (TimeoutException ignored) {
            // The popup is optional.
        }
    }

    private void applyMinimumPrice() {
        List<WebElement> sliders = driver.findElements(
                By.cssSelector("input[id*='lower-bound-slider']"));
        if (sliders.isEmpty()) {
            System.out.println("No price slider, skipping filter.");
            return;
        }

        for (int i = 0; i < 10; i++) {
            sliders.get(0).sendKeys(Keys.ARROW_RIGHT);
        }
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[aria-label*='Submit price range']")));
        submit.click();
        wait.until(ExpectedConditions.stalenessOf(submit));
    }
}
