package com.chromatech.stepDefinitions;

import com.chromatech.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import com.chromatech.utils.WebDriverUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class LoginSteps {
    
    LoginPage loginPage = new LoginPage();
    
    @Given("a user is on the login page")
    public void a_user_is_on_the_login_page() {
        //WebDriverUtils.initBrowser();
        WebDriverUtils.driver.get("https://chroma.mexil.it/site/login");
        //WebDriverUtils.tearDown();
    }
    
    @Given("a user is on the login page {string}")
    public void a_user_is_on_the_login_page(String url) {
        //WebDriverUtils.initBrowser();
        WebDriverUtils.driver.get(url);
        //WebDriverUtils.tearDown();
    }

    @When("the user enters username {string} in the username text box and enters password {string} in the password text box")
    public void userEntersCredentials(String username, String password) throws InterruptedException {
        //WebDriverUtils.initBrowser();
        //WebDriverUtils.driver.findElement(By.xpath("//input[@id='form-username']")).sendKeys(username);
        loginPage.usernameTextBox.sendKeys(username);
        //loginPage.enterUsername(username); //melhor usar a opção acima
        //WebDriverUtils.driver.findElement(By.xpath("//input[@id='form-password']")).sendKeys(password);
        loginPage.passwordTextBox.sendKeys(password);
        Thread.sleep(2000);
        //WebDriverUtils.tearDown();
    }

    @And("clicks on the Sign In button")
    public void clicks_on_the_Sign_In_button() {
        //WebDriverUtils.driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
        loginPage.signInButton.click();
    }

    
    @Then("the user is directed to the dashboard page that has url {string}")
    public void the_user_is_directed_to_the_dashboard_page_that_has_url(String expectedUrl) {
        String actualUrl = WebDriverUtils.driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "The user is not on the expected dashboard page.");
    }

}