package com.labcorp.careers.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.labcorp.careers.utils.DriverFactory;

public class ITJobsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ITJobsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = DriverFactory.getWait();
    }

    public void selectJobByTitle(String jobTitle) {
        // 1. Use the data attribute to find the link directly
        // This is highly stable and ignores URL/text formatting issues
        String xpath = String.format("//a[@data-ph-at-job-title-text='%s']", jobTitle);
        By jobLinkLocator = By.xpath(xpath);
        
        // 2. Wait for the element to be visible
        WebElement jobLink = wait.until(ExpectedConditions.visibilityOfElementLocated(jobLinkLocator));
        
        // 3. Scroll it into view (crucial for modern sites that load elements dynamically)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", jobLink);
        
        // 4. Click the link
        wait.until(ExpectedConditions.elementToBeClickable(jobLink)).click();
    }
}