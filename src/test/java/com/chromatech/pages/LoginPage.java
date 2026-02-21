package com.chromatech.pages;

import com.chromatech.utils.WebDriverUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    @FindBy(xpath = "//input[@id='form-username']")
    public WebElement usernameTextBox;

    @FindBy(xpath = "//input[@id='form-password']")
    public WebElement passwordTextBox;
    
    @FindBy(xpath = "//button[normalize-space()='Sign In']")
    public WebElement signInButton;
    
    public void enterUsername(String username) {
        usernameTextBox.sendKeys(username);
    }

    public LoginPage() {
        PageFactory.initElements(WebDriverUtils.driver, this);
    }

}
