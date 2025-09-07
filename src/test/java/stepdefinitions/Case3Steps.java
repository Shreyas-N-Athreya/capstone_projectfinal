package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.RegisterPage;

public class Case3Steps {
    RegisterPage reg = new RegisterPage(DriverFactory.getDriver());

    @When("I register with name {string} email {string} password {string}")
    public void register(String name, String email, String pass) {
        String useEmail = email;
        if (email.contains("_base")) {
            // make unique
            useEmail = email.replace("_base","") .replace("@", System.currentTimeMillis()+"@");
        }
        reg.register(name, useEmail, pass);
    }

    @Then("I should see registration success message")
    public void seeRegSuccess() {
        String r = reg.getResult();
        Assert.assertTrue(r.contains("Your registration completed"), "Registration success not shown: " + r);
    }

    @Then("I should see duplicate email warning")
    public void seeDupWarning() {
        String e = reg.getError();
        Assert.assertTrue(e!=null && !e.isEmpty(), "Expected duplicate email warning");
    }
}
