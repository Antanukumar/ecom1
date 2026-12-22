package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

            // Open Amazon
            driver.get("https://www.amazon.com");

            // Close the popup if it appears
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(
                                By.cssSelector("input[data-action-type='DISMISS']")))
                        .click();
            } catch (TimeoutException e) {
                System.out.println("No popup, continuing.");
            }

            // Search
            WebElement search = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("twotabsearchtextbox")));
            search.sendKeys("iPhone", Keys.ENTER);

            // Move the minimum price handle
            WebElement minSlider = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("input[id*='lower-bound-slider']")));

            for (int i = 0; i < 10; i++) {
                minSlider.sendKeys(Keys.ARROW_RIGHT);
            }

            // Apply the price filter
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[aria-label*='Submit price range']"))).click();

            // Wait for the results
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("div[data-component-type='s-search-result']")));

            // Scroll down
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, 800);");

            System.out.println("Done.");

        } finally {
            // Uncomment to close the browser when done
            // driver.quit();
        }
    }
}