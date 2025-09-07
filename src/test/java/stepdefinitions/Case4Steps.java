package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.*;

public class Case4Steps {
    HomePage home = new HomePage(DriverFactory.getDriver());
    SearchPage search = new SearchPage(DriverFactory.getDriver());
    ProductPage product = new ProductPage(DriverFactory.getDriver());
    CartPage cart = new CartPage(DriverFactory.getDriver());

    @And("I select first search result")
    public void selectFirst() {
        search.selectFirstResult();
    }

    @And("I open book {string}")
    public void openBook(String bookName) {
        home.openBook(bookName);
    }

    @And("I add the item to cart")
    public void addToCart() {
        product.addToCart();
    }

    @Then("I should see the add-to-cart success message")
    public void seeAddSuccess() {
        String msg = product.getAddToCartMessage();
        Assert.assertTrue(msg != null && !msg.isEmpty(), 
                "Add to cart success message not shown. Got: " + msg);

        // go to cart and validate items
        home.goToCart();
        Assert.assertTrue(cart.hasItems(), "Cart has no items after add to cart");
    }
}
