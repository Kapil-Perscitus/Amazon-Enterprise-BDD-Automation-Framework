package com.ecommerce.stepdefinitions;

import com.ecommerce.base.DriverFactory;
import com.ecommerce.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage();

    @Given("User launches application")
    public void user_launches_application() {
        driver.get("https://www.saucedemo.com");
    }

    @When("User logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @Then("User should see home page")
    public void user_should_see_home_page() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Swag Labs"));
    }
}
