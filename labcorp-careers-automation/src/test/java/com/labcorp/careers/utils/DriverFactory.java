// Declares the package this class belongs to, matching the folder structure
package com.labcorp.careers.utils;

// Imports WebDriverManager, which auto-downloads the correct ChromeDriver binary
import io.github.bonigarcia.wdm.WebDriverManager;
// Imports the core Selenium WebDriver interface
import org.openqa.selenium.WebDriver;
// Imports Chrome-specific options so we can configure Chrome's launch behavior
import org.openqa.selenium.chrome.ChromeOptions;
// Imports the Chrome-specific WebDriver implementation
import org.openqa.selenium.chrome.ChromeDriver;
// Imports Duration, used to express explicit wait timeouts
import java.time.Duration;
// Imports Selenium's explicit-wait helper class
import org.openqa.selenium.support.ui.WebDriverWait;

// This class centralizes creation/teardown of the browser so every step class shares one instance
public class DriverFactory {

    // A single shared WebDriver instance for the current test thread
    private static WebDriver driver;
    // A single shared WebDriverWait instance tied to that driver
    private static WebDriverWait wait;

    // Private constructor prevents anyone from instantiating this utility class
    private DriverFactory() {
    }

    // Creates (if needed) and returns the shared Chrome WebDriver instance
    public static WebDriver getDriver() {
        // Only create a new driver if one does not already exist, avoiding duplicate browsers
        if (driver == null) {
            // Asks WebDriverManager to locate/download the ChromeDriver version matching installed Chrome
            WebDriverManager.chromedriver().setup();
            // Creates a new ChromeOptions object to configure how Chrome launches
            ChromeOptions options = new ChromeOptions();
            // Starts Chrome maximized so elements are not hidden by a small viewport
            options.addArguments("--start-maximized");
            // Disables the "Chrome is being controlled by automated software" info bar/notifications popup
            options.addArguments("--disable-notifications");
            // Instantiates the actual ChromeDriver browser session with the configured options
            driver = new ChromeDriver(options);
            // Sets an implicit wait as a safety net on top of explicit waits used per-step
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
            // Builds a reusable explicit wait object with a 15 second timeout for dynamic content
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }
        // Returns the (now guaranteed non-null) driver instance to the caller
        return driver;
    }

    // Returns the shared WebDriverWait so step/page classes can wait on specific conditions
    public static WebDriverWait getWait() {
        // Ensures the driver (and therefore the wait) has been initialized before returning it
        if (wait == null) {
            // Calling getDriver() triggers initialization of both driver and wait
            getDriver();
        }
        // Returns the initialized wait object
        return wait;
    }

    // Cleanly shuts down the browser and clears references so the next scenario starts fresh
    public static void quitDriver() {
        // Only attempt to quit if a driver actually exists
        if (driver != null) {
            // Closes all browser windows and ends the WebDriver session
            driver.quit();
            // Clears the static reference so getDriver() creates a fresh session next time
            driver = null;
            // Clears the wait reference tied to the now-dead driver
            wait = null;
        }
    }
}
