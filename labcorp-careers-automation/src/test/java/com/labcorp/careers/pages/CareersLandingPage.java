// Declares the package this class belongs to
package com.labcorp.careers.pages;

// Imports WebDriver to control the browser
import org.openqa.selenium.WebDriver;
// Imports WebElement to represent found page elements
import org.openqa.selenium.WebElement;
// Imports By for defining multiple locator strategies
import org.openqa.selenium.By;
// Imports JavascriptExecutor so we can scroll the element into view before clicking
import org.openqa.selenium.JavascriptExecutor;
// Imports ExpectedConditions, reusable wait conditions
import org.openqa.selenium.support.ui.ExpectedConditions;
// Imports WebDriverWait, the explicit wait mechanism
import org.openqa.selenium.support.ui.WebDriverWait;
// Imports our shared driver/wait factory
import com.labcorp.careers.utils.DriverFactory;

// Page Object representing the careers.labcorp.com landing page (reached after clicking "Careers")
public class CareersLandingPage {

    // Holds the WebDriver reference for this page object
    private final WebDriver driver;
    // Holds the shared explicit wait
    private final WebDriverWait wait;

    // LOCATOR (By.linkText): the "IT Jobs" category link, found further down the careers home page
    // NOTE: confirm the exact visible text/case via DevTools; site copy is sometimes "IT Jobs" vs "Information Technology"
    private final By itJobsLink = By.linkText("IT Jobs");

    // Constructor receives the driver so actions can be performed on the live browser
    public CareersLandingPage(WebDriver driver) {
        // Stores the injected driver
        this.driver = driver;
        // Retrieves the shared explicit wait instance
        this.wait = DriverFactory.getWait();
    }

    // Scrolls the page down until the IT Jobs link is in view, then clicks it
    public void scrollToAndClickItJobsLink() {
        // Waits until the IT Jobs link exists in the DOM (it may be below the initial viewport)
        WebElement itJobs = wait.until(ExpectedConditions.presenceOfElementLocated(itJobsLink));
        // Casts the driver to JavascriptExecutor so we can run a scroll-into-view script
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        // Scrolls the element to the center of the viewport, mimicking a real user scrolling down
        jsExecutor.executeScript("arguments[0].scrollIntoView({block: 'center'});", itJobs);
        // Waits until the link is clickable now that it has scrolled into view
        WebElement clickableItJobs = wait.until(ExpectedConditions.elementToBeClickable(itJobsLink));
        // Clicks the IT Jobs link, navigating to the filtered list of IT job postings
        clickableItJobs.click();
    }

    // Confirms the browser is back on the careers home/landing page (used after "Careers Home" navigation)
    public boolean isOnCareersHomePage() {
        // Waits until the IT Jobs link is visible again, proving we're back on the careers landing page
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itJobsLink)) != null;
    }
}
