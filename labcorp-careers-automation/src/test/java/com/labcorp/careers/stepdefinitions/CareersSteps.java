// Declares the package this class belongs to
package com.labcorp.careers.stepdefinitions;

// Imports the Cucumber annotation that maps a Gherkin "Given" line to a Java method
import io.cucumber.java.en.Given;
// Imports the Cucumber annotation that maps a Gherkin "When" line to a Java method
import io.cucumber.java.en.When;
// Imports the Cucumber annotation that maps a Gherkin "Then" line to a Java method
import io.cucumber.java.en.Then;
// Imports JUnit's Assert class, which provides the assertEquals/assertTrue methods
import org.junit.Assert;
// Imports WebDriver so we can pass the live browser session into our page objects
import org.openqa.selenium.WebDriver;
// Imports our shared driver/wait factory
import com.labcorp.careers.utils.DriverFactory;
// Imports the HomePage page object
import com.labcorp.careers.pages.HomePage;
// Imports the CareersLandingPage page object
import com.labcorp.careers.pages.CareersLandingPage;
// Imports the ITJobsPage page object
import com.labcorp.careers.pages.ITJobsPage;
// Imports the JobListingPage page object
import com.labcorp.careers.pages.JobListingPage;
// Imports the ApplicationPage page object
import com.labcorp.careers.pages.ApplicationPage;

// This class contains every step definition method referenced by LabcorpJobSearch.feature
public class CareersSteps {

    // Holds the live WebDriver instance shared across all step methods in this scenario
    private final WebDriver driver = DriverFactory.getDriver();

    // Lazily-created page object for the Labcorp homepage
    private final HomePage homePage = new HomePage(driver);
    // Lazily-created page object for the careers.labcorp.com landing page
    private final CareersLandingPage careersLandingPage = new CareersLandingPage(driver);
    // Lazily-created page object for the IT Jobs filtered listing page
    private final ITJobsPage itJobsPage = new ITJobsPage(driver);
    // Lazily-created page object for an individual job posting page
    private final JobListingPage jobListingPage = new JobListingPage(driver);
    // Lazily-created page object for the application confirmation page
    private final ApplicationPage applicationPage = new ApplicationPage(driver);

    // Step 1: opens Chrome and navigates to the Labcorp homepage
    @Given("the user opens Chrome and navigates to the Labcorp homepage")
    public void the_user_opens_chrome_and_navigates_to_the_labcorp_homepage() {
        // Delegates the actual navigation to the HomePage page object
        homePage.open();
    }

    // Step 2: clicks the Careers link found on the homepage
    @When("the user clicks the Careers link")
    public void the_user_clicks_the_careers_link() {
        // Delegates the click action to the HomePage page object
        homePage.clickCareersLink();
    }

    // Step 3: scrolls the careers landing page down and clicks the IT Jobs link
    @When("the user scrolls to and clicks the IT Jobs link")
    public void the_user_scrolls_to_and_clicks_the_it_jobs_link() {
        // Delegates the scroll-and-click action to the CareersLandingPage page object
        careersLandingPage.scrollToAndClickItJobsLink();
    }

    // Step 4: clicks the specific job result matching the given title on the IT Jobs listing
    @When("the user selects the job listing titled {string}")
    public void the_user_selects_the_job_listing_titled(String jobTitle) {
        // Delegates the selection/click action to the ITJobsPage page object
        itJobsPage.selectJobByTitle(jobTitle);
    }

    // Step 5a: asserts the job title displayed on the posting matches the expected value
    @Then("the job posting title should be {string}")
    public void the_job_posting_title_should_be(String expectedTitle) {
        // Reads the actual title text from the live job posting page
        String actualTitle = jobListingPage.getJobTitle();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Job title mismatch on posting page", expectedTitle, actualTitle);
    }

    // Step 5b: asserts the job location displayed on the posting matches the expected value
    @Then("the job posting location should be {string}")
    public void the_job_posting_location_should_be(String expectedLocation) {
        // Reads the actual location text from the live job posting page
        String actualLocation = jobListingPage.getJobLocation();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Job location mismatch on posting page", expectedLocation, actualLocation);
    }

    // Step 5c: asserts the Job ID displayed on the posting matches the expected value
    @Then("the job posting Job ID should be {string}")
    public void the_job_posting_job_id_should_be(String expectedJobId) {
        // Reads the actual Job ID text from the live job posting page
        String actualJobId = jobListingPage.getJobId();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Job ID mismatch on posting page", expectedJobId, actualJobId);
    }

    // Step 5d-1: asserts the first Job Responsibilities bullet matches the expected text exactly
    @Then("the first job responsibility should read {string}")
    public void the_first_job_responsibility_should_read(String expectedText) {
        // Reads the actual first responsibility bullet text from the live job posting page
        String actualText = jobListingPage.getFirstResponsibility();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("First job responsibility mismatch", expectedText, actualText);
    }

    // Step 5d-2: asserts the second Job Responsibilities bullet matches the expected text exactly
    @Then("the second job responsibility should read {string}")
    public void the_second_job_responsibility_should_read(String expectedText) {
        // Reads the actual second responsibility bullet text from the live job posting page
        String actualText = jobListingPage.getSecondResponsibility();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Second job responsibility mismatch", expectedText, actualText);
    }

    // Step 5d-3: asserts the third Job Responsibilities bullet matches the expected text exactly
    @Then("the third job responsibility should read {string}")
    public void the_third_job_responsibility_should_read(String expectedText) {
        // Reads the actual third responsibility bullet text from the live job posting page
        String actualText = jobListingPage.getThirdResponsibility();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Third job responsibility mismatch", expectedText, actualText);
    }

    // Step 6: clicks the Apply Now button on the job posting page
    @When("the user clicks the Apply Now button")
    public void the_user_clicks_the_apply_now_button() {
        // Delegates the click action to the JobListingPage page object
        jobListingPage.clickApplyNow();
    }

    // Step 6 assertion: confirms the job title carried over correctly to the application page
    @Then("the application page job title should be {string}")
    public void the_application_page_job_title_should_be(String expectedTitle) {
        // Reads the actual title text from the live application page
        String actualTitle = applicationPage.getJobTitle();
        // Compares actual vs expected and fails the test with a clear message if they differ
        Assert.assertEquals("Job title mismatch on application page", expectedTitle, actualTitle);
    }

    // Step 7: clicks the "Careers Home" link on the application page
    @When("the user clicks Careers Home")
    public void the_user_clicks_careers_home() {
        // Delegates the click action to the ApplicationPage page object
        applicationPage.clickCareersHome();
    }

    // Final check: confirms the browser is back on the careers landing/home page
    @Then("the user should see the careers home page")
    public void the_user_should_see_the_careers_home_page() {
        // Asks the CareersLandingPage page object to confirm the IT Jobs link is visible again
        boolean onCareersHome = careersLandingPage.isOnCareersHomePage();
        // Asserts that we did in fact land back on the careers home page
        Assert.assertTrue("Expected to return to the careers home page", onCareersHome);
    }
}
