package com.mobile.tests.steps;

import org.junit.Assert;

import com.mobile.framework.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private LoginPage getLoginPage() {
        return new LoginPage();
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        Assert.assertTrue(
                "Login page is not displayed",
                getLoginPage().isLoginPageDisplayed()
        );
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String username, String password) {
        Assert.assertTrue(
                "Could not fill login credentials",
                getLoginPage().fillLoginCredentials(username, password)
        );
    }

    @When("the user taps the login button")
    public void theUserTapsTheLoginButton() {
        Assert.assertTrue(
                "Could not tap login button",
                getLoginPage().clickLoginButton()
        );
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        Assert.assertTrue(
                "Login action failed",
                getLoginPage().login(username, password)
        );
    }

    @Then("the user should be logged in successfully")
    public void theUserShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(
                "Login was not successful",
                getLoginPage().isLoginSuccessful()
        );
    }

    @Then("the login page should remain displayed")
    public void theLoginPageShouldRemainDisplayed() {
        Assert.assertTrue(
                "Login page should remain displayed",
                getLoginPage().isLoginPageDisplayed()
        );
    }
}