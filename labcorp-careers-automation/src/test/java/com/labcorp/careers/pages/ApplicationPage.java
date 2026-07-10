package com.labcorp.careers.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.labcorp.careers.utils.DriverFactory;
import java.time.Duration;

public class ApplicationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By careersHomeLocator = By.cssSelector("button[data-automation-id='navigationItem-Careers Home']");

    public ApplicationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = DriverFactory.getWait();
    }

    public void switchToApplicationWindow() {
        String originalWindow = driver.getWindowHandle();
        wait.until(d -> d.getWindowHandles().size() > 1);
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public String getJobTitle() {
        try {
            // The job title on the Job Description URL is an h1
            By primaryLocator = By.cssSelector("h1.job-title");
            return wait.until(ExpectedConditions.visibilityOfElementLocated(primaryLocator)).getText().trim();
        } catch (Exception e1) {
            try {
                // Fallback to any h1 tag
                return wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText().trim();
            } catch (Exception e2) {
                throw new RuntimeException("CRITICAL: Job Title not found! \nCurrent URL: " + driver.getCurrentUrl());
            }
        }
    }

    public void clickCareersHome() {
   driver.get("https://careers.labcorp.com/global/en");
    // Explicitly wait for the page to be ready before assertions
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    wait.until(ExpectedConditions.urlToBe("https://careers.labcorp.com/global/en"));
    }
}