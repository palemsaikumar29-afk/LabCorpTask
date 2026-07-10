package com.labcorp.careers.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.labcorp.careers.utils.DriverFactory;

public class JobListingPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By jobTitleHeading = By.cssSelector("h1.job-title");
    private final By jobLocationText = By.className("job-location");
    private final By jobIdLocator = By.className("jobId");

    public JobListingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = DriverFactory.getWait();
    }

    public void clickJobByTitle(String jobTitle) {
        String xpath = String.format("//a[@data-ph-at-job-title-text='%s']", jobTitle);
        WebElement jobLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", jobLink);
        jobLink.click();
    }

    /**
     * Hardened method to get responsibility by index.
     * Searches for the bold text header and navigates to the sibling list.
     */
    private String getResponsibilityByOrder(int order) {
        // We use JavaScript to locate the parent container first
        String js = String.format(
            "var boldElements = Array.from(document.querySelectorAll('b'));" +
            "var header = boldElements.find(el => el.innerText.includes('Job Responsibilities'));" +
            "if (!header) return null;" +
            "var container = header.closest('div');" +
            "var list = container.querySelector('ul');" +
            "if (!list) return null;" +
            "var items = list.querySelectorAll('li');" +
            "return items.length >= %d ? items[%d].textContent.trim() : null;", order, order - 1);

        // We wait for the JS to return a non-null result
        String result = wait.until(d -> {
            Object val = ((JavascriptExecutor) d).executeScript(js);
            return (val != null) ? val.toString() : null;
        });

        // Normalize text to remove special hidden characters
        return result.replaceAll("[\\u2013\\u2014\\u00A0]", "-").replaceAll("\\s+", " ");
    }

    public String getFirstResponsibility() { return getResponsibilityByOrder(1); }
    public String getSecondResponsibility() { return getResponsibilityByOrder(2); }
    public String getThirdResponsibility() { return getResponsibilityByOrder(3); }

    public String getJobTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleHeading)).getText().trim();
    }

    public String getJobLocation() {
        WebElement loc = wait.until(ExpectedConditions.visibilityOfElementLocated(jobLocationText));
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].lastChild.textContent.trim();", loc);
    }

    public String getJobId() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(jobIdLocator)).getText().trim().replaceAll("[^0-9]", "");
    }

    public void clickApplyNow() {
   // We use JavaScript to locate the button by its specific 'data' attribute, 
    // which is the only reliable way to find it on this platform.
    String jsFindAndClick = 
        "var btn = document.querySelector(\"a[data-ph-at-id='apply-link']\");" +
        "if (btn) {" +
        "    btn.scrollIntoView({block: 'center'});" +
        "    btn.click();" +
        "    return 'SUCCESS';" +
        "} else {" +
        "    return 'NOT_FOUND';" +
        "}";

    // Use a fluent wait to poll until the JS returns 'SUCCESS'
    wait.until(d -> {
        String status = (String) ((JavascriptExecutor) d).executeScript(jsFindAndClick);
        return "SUCCESS".equals(status);
    });
    }
}