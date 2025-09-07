package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.HomePage;

public class Case1Steps {
    HomePage home = new HomePage(DriverFactory.getDriver());

    @When("I navigate to the {string} category")
    public void navigateCategory(String cat) {
        home.navigateToCategory(cat);
    }

    @Then("I should see product listings on category page")
    public void seeProducts() {
        Assert.assertTrue(home.hasProductListings(), "Product listings not found");
    }

    @Then("I should not see broken images on the page")
    public void noBrokenImages() {
        Assert.assertFalse(home.hasBrokenImages(), "Broken images found on page");
    }
}
