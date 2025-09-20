package com.BlazeDemo.Pages.Components;

import com.BlazeDemo.Drivers.GuiDriver;
import com.BlazeDemo.Utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupPage {
    private GuiDriver driver;
    private final String SignUpEndPoint = "/signup";
    public SignupPage(GuiDriver driver) {
        this.driver = driver;
    }


    //locators
    private final By SignUpErrorMessage = By.xpath("//p[.='Email Address already exist!']");
    private final By SignUpIcon = By.xpath("//h2[@data-qa='account-created']");
    private final By PasswordTextBoxSignUp = By.xpath("//input[@id='password']");
    private final By firstCheckBox = By.xpath("//input[@name='newsletter']");
    private final By SecondCheckBox = By.xpath("//input[@name='optin']");
    private final By DayOfBirth = By.xpath("//select[@id='days']");
    private final By MonthOfBirth = By.xpath("//select[@data-qa='months']");
    private final By YearOfBirth = By.xpath("//select[@id='years']");
    private final By FirstNameTextBox = By.xpath("//input[@data-qa='first_name']");
    private final By LastNameTextBox = By.xpath("//input[@data-qa='last_name']");
    private final By CompanyNameTextBox = By.xpath("//input[@data-qa='company']");
    private final By AddressTextBox = By.xpath("//input[@data-qa='address']");
    private final By Address2TextBox = By.xpath("//input[@data-qa='address2']");
    private final By StateTextBox = By.xpath("//input[@data-qa='state']");
    private final By CityTextBox = By.xpath("//input[@data-qa='city']");
    private final By ZipCodeTextBox = By.xpath("//input[@data-qa='zipcode']");
    private final By MobileNoTextBox = By.xpath("//input[@data-qa='mobile_number']");
    private final By CreateAccountButton = By.xpath("//button[@data-qa='create-account']");
    private final By CountryDropDown = By.xpath("//select[@data-qa='country']");
    private final By ConfirmSignUpMessage = By.xpath("//b[.='Account Created!']");
    private final By ContinueButton = By.xpath("//a[.='Continue']");


    //Actions
    @Step("Navigate to login and signup page")
    public SignupPage navigateToSignUpPage() {
        driver.browser().navigateTo(PropertyReader.getProperty("BaseUrl_Web") +SignUpEndPoint);
        return this;
    }
    @Step("choose title (Mr/Mrs)")
    public SignupPage ChooseTitle (String Title) {
        By TitleLocator = By.xpath("//input[@value='"+Title+"']");
        driver.element().click(TitleLocator);
        return this;
    }
    @Step("Fill Signup Form")
    public SignupPage FillSignupForm(String Title , String FirstName, String LastName, String CompanyName, String Address, String State, String City, String ZipCode, String MobileNo , String SignUpPassword , String Address2 , String Country , String Day , String Month , String Year )
    {
        ChooseTitle(Title);
        driver.element().type(PasswordTextBoxSignUp ,SignUpPassword );
        driver.element().SelectFromDropDown(DayOfBirth ,Day);
        driver.element().SelectFromDropDown(MonthOfBirth ,Month);
        driver.element().SelectFromDropDown(YearOfBirth ,Year);
        driver.element().click(firstCheckBox);
        driver.element().click(SecondCheckBox);
        driver.element().type(FirstNameTextBox ,FirstName );
        driver.element().type(LastNameTextBox ,LastName );
        driver.element().type(CompanyNameTextBox ,CompanyName );
        driver.element().type(AddressTextBox ,Address );
        driver.element().type(Address2TextBox ,Address2 );
        driver.element().SelectFromDropDown(CountryDropDown ,Country );
        driver.element().type(StateTextBox ,State );
        driver.element().type(CityTextBox ,City );
        driver.element().type(ZipCodeTextBox ,ZipCode );
        driver.element().type(MobileNoTextBox ,MobileNo );
        return this;
    }

    @Step("Click on create account button" )
    public SignupPage ClickOnCreateAccountButton() {
        driver.element().click(CreateAccountButton);
        return this;
    }
    @Step("Click on Continue button" )
    public NavigationBarComponent ClickOnContinueButton() {
        driver.element().click(ContinueButton);
        return new NavigationBarComponent(driver);
    }


    //Validations
    @Step("Validate that i am in SignUp Page ")
    public SignupPage ValidationAccountIsCreated () {
        driver.verification().isElementVisible(SignUpIcon);
        return this;
    }

    @Step("Validate that i Signed Up in ")
    public SignupPage ValidationLoggingIn () {
        driver.verification().isElementVisible(ConfirmSignUpMessage);
        return this;
    }
    @Step("Verify SignUp error message ")
    public Signup_LoginPage VerifySignUpErrorMessage () {
        driver.verification().isElementVisible(SignUpErrorMessage);
        return new Signup_LoginPage(driver);
    }


}