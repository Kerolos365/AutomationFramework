package com.BlazeDemo.Pages.Components;

import com.BlazeDemo.Drivers.GuiDriver;
import com.BlazeDemo.Utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Signup_LoginPage {
    private GuiDriver driver;
    private final String LoginEndPoint = "/login";
    public Signup_LoginPage(GuiDriver driver) {
    this.driver = driver;
    }

    //Locators
    private final By LogInIcon = By.xpath("//h2[.='Login to your account']");
    private final By EmailTextBoxLogin = By.xpath("//input[@data-qa='login-email']");
    private final By PasswordTextBoxLogin = By.xpath("//input[@data-qa='login-password']");
    private final By NameTextBoxSignUp = By.xpath("//input[@placeholder='Name']");
    private final By EmailTextBoxSignUp = By.xpath("//input[@data-qa='signup-email']");
    private final By LoginButton = By.xpath("//button[@data-qa='login-button']");
    private final By SignUpButton = By.xpath("//button[@data-qa='signup-button']");
    private final By LogOutButton = By.xpath("//a[@href='/logout']");
    private final By SignUpErrorMessage = By.xpath("//p[.='Email Address already exist!']");
    private final By LoginErrorMessage = By.xpath("//p[.='Your email or password is incorrect!']");

    //Actions
    @Step ("Navigate to login and signup page")
    public Signup_LoginPage navigateToLoginAndSignUpPage() {
        driver.browser().navigateTo(PropertyReader.getProperty("BaseUrl_Web") +LoginEndPoint);
        return this;
    }
    @Step("Enter email in email text box")
    public Signup_LoginPage enterLoginEmail (String loginEmail) {
        driver.element().type(EmailTextBoxLogin, loginEmail);
        return this;
    }
    @Step("Enter password in password text box")
    public Signup_LoginPage enterLoginPassword (String LoginPassword) {
        driver.element().type(PasswordTextBoxLogin, LoginPassword);
        return this;
    }
    @Step("Click Login Button")
    public Signup_LoginPage ClickLoginButton () {
        driver.element().click(LoginButton);
        return this;
    }
    @Step("Enter name in name text box")
    public Signup_LoginPage enterSignUpName (String SignUpName) {
        driver.element().type(NameTextBoxSignUp, SignUpName);
        return this;
    }
    @Step("Enter email in email text box")
    public Signup_LoginPage enterSignUpEmail (String SignUpEmail) {
        driver.element().type(EmailTextBoxSignUp, SignUpEmail);
        return this;
    }

    @Step("Click SignUp Button")
    public SignupPage ClickSignUpButton () {
        driver.element().click(SignUpButton);
        return new SignupPage(driver);
    }



    //validations
    @Step("Validate that i am in login Page ")
    public Signup_LoginPage ValidationBeingInLoginPage () {
        driver.verification().isElementVisible(LogInIcon);
        return this;
    }

    @Step("Validate that i logged in ")
    public Signup_LoginPage ValidationLoggingIn () {
        driver.verification().isElementVisible(LogOutButton);
        return this;
    }

    @Step("Verify Login error message ")
    public Signup_LoginPage VerifyLoginErrorMessage () {
        driver.verification().isElementVisible(LoginErrorMessage);
        return this;
    }
    @Step("Verify SignUp error message ")
    public Signup_LoginPage VerifySignUpErrorMessage (String expectedName) {
        driver.verification().isElementVisible(SignUpErrorMessage);
        String ActualName = driver.element().findElement(SignUpErrorMessage).getText();
        driver.verification().Equals(ActualName , expectedName ,"error message not as expected");
        return this;
    }



}