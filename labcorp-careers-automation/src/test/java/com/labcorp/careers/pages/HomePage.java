// Declares the package this class belongs to
package com.labcorp.careers.pages;

// Imports the WebDriver interface used to control the browser
import org.openqa.selenium.WebDriver;
// Imports WebElement, which represents a single element found on the page
import org.openqa.selenium.WebElement;
// Imports By, used to define different locator strategies (id, css, xpath, etc.)
import org.openqa.selenium.By;
// Imports the condition helper used with explicit waits
import org.openqa.selenium.support.ui.ExpectedConditions;
// Imports the explicit wait class itself
import org.openqa.selenium.support.ui.WebDriverWait;
// Imports our shared driver/wait factory
import com.labcorp.careers.utils.DriverFactory;

// Page Object representing www.labcorp.com, the very first page of the journey
public class HomePage {

    // Holds the WebDriver reference passed in from the step definitions
    private final WebDriver driver;
    // Holds the shared explicit wait reference used to avoid flaky timing issues
    private final WebDriverWait wait;

    // Locator for the cookie banner "Accept All Cookies" button
    private final By acceptCookiesBtn = By.id("onetrust-accept-btn-handler");
    
    // LOCATOR 1 (By.linkText): finds the "Careers" navigation link by its exact visible text
    private final By careersLink = By.linkText("Careers");



    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = DriverFactory.getWait();
    }

    // Navigates the browser to the Labcorp public homepage
    public void open() {
        // Instructs the browser to load the target URL
        driver.get("https://www.labcorp.com");
        // Waits until the document has fully rendered the <body> tag before proceeding
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        WebElement acceptBtn = driver.findElement(By.id("onetrust-accept-btn-handler"));
        acceptBtn.click();
    }

    // Clicks the Careers link to begin navigating toward the job search
    public void clickCareersLink() {
        // Waits until the Careers link is not just present but actually clickable (visible + enabled)
        WebElement careers = wait.until(ExpectedConditions.elementToBeClickable(careersLink));
        // Performs the click, which triggers navigation to the Careers landing page/site
        careers.click();
    }

    // Clicks the Accept All Cookies button on the cookie banner if present
    public void acceptCookies() {
        try {
            WebElement accept = wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesBtn));
            accept.click();
        } catch (Exception e) {
            // ignore if not present or clickable
        }
    }
}
