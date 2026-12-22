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

public class Amazon {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            driver.manage().window().maximize();
            driver.get("https://www.amazon.com");

            // Dismiss the location or sign-in prompt if it appears.
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(
                                By.cssSelector("input[data-action-type='DISMISS']")))
                        .click();
            } catch (TimeoutException ignored) {
                // The prompt is optional.
            }

            WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("twotabsearchtextbox")));
            search.sendKeys("iPhone", Keys.ENTER);

            By firstProductLink = By.cssSelector(
                    "div[data-component-type='s-search-result'] h2 a");

            wait.until(ExpectedConditions.presenceOfElementLocated(firstProductLink));

            // Apply the minimum price slider when Amazon exposes it.
            try {
                WebElement minSlider = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.presenceOfElementLocated(
                                By.cssSelector("input[id*='lower-bound-slider']")));

                for (int i = 0; i < 10; i++) {
                    minSlider.sendKeys(Keys.ARROW_RIGHT);
                }

                driver.findElement(
                        By.cssSelector("input[aria-label*='Submit price range']")).click();

                // Wait for refreshed search results.
                wait.until(ExpectedConditions.presenceOfElementLocated(firstProductLink));
            } catch (TimeoutException ignored) {
                System.out.println(
                        "Price slider was not available; continuing without the filter.");
            }

            WebElement product = wait.until(
                    ExpectedConditions.elementToBeClickable(firstProductLink));
            product.click();

            // Wait until Amazon opens the product page.
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/dp/"),
                    ExpectedConditions.presenceOfElementLocated(By.id("productTitle"))
            ));


            By productTitle = By.cssSelector(
                    "div[data-component-type='s-search-result'] h2 a");

            WebElement click = wait.until(
                    ExpectedConditions.elementToBeClickable(productTitle));
            click.click();
            
        } finally {
            // Close Chrome when the script finishes.
//            driver.quit();
        }
    }
}