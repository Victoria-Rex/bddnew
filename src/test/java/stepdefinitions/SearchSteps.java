package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.SearchPage;
import utils.DriverFactory;

import static org.testng.Assert.assertTrue;

public class SearchSteps {

    WebDriver driver;
    SearchPage searchPage;

    @Given ("I am on the duckduckgo browser")
    public void i_am_on_the_duckduckgo_browser() {
        //driver = new ChromeDriver();
        //driver.manage().window().maximize();
        driver = DriverFactory.initializeDriver();
        DriverFactory.getDriver().get("https://start.duckduckgo.com/");
        searchPage = new SearchPage(driver);


    }
    @When ("I click on Homepage link")
    public void i_click_on_Homepage_link() {
        String title = searchPage.clickHomepageLink();
        //assertTrue(driver.getTitle().equals(title));

    }
    @Then ("I should be redirected to the respective search page")
    public void i_should_be_redirected_to_the_respective_search_page() {

        searchPage.searchBoxText();

        assertTrue(driver.getCurrentUrl().contains("Selenium"));

    }
}
