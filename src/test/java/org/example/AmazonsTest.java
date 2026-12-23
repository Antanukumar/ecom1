
        package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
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

public class AmazonsTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void screenshot() throws IOException {
        driver.get("https://www.amazon.com/");

        wait.until(d -> d.findElement(By.tagName("body")).isDisplayed());

        File screenshot =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        Path folder = Paths.get(System.getProperty("user.dir"), "screenshot1");
        Files.createDirectories(folder);

        Path destination = folder.resolve("featureproduct.png");
        Files.copy(screenshot.toPath(), destination,
                StandardCopyOption.REPLACE_EXISTING);

        System.out.print("Screenshot saved to: " + destination.toAbsolutePath());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
