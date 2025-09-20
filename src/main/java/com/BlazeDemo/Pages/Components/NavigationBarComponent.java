package com.BlazeDemo.Pages.Components;

import com.BlazeDemo.Drivers.GuiDriver;
import com.BlazeDemo.Utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private final GuiDriver driver;
    //Initialize the driver obj
    public NavigationBarComponent(GuiDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By HomeButton = By.xpath("//a[.=' Home']");
    private final By ProductsButton = By.cssSelector("a[href='/products']");
    private final By LogOutButton = By.cssSelector("a[href='/logout']");
    private final By DeleteAccountButton = By.cssSelector("a[href='/delete_account']");
    private final By CartButton = By.xpath("//a[.=' Cart']");
    private final By Signup_Login_Button = By.xpath("//a[.=' Signup / Login']");
    private final By TestCasesButton = By.xpath("//a[.=' Test Cases']");
    private final By ApiTestingButton = By.xpath("//a[.=' API Testing']");
    private final By VideoTutorialsButton = By.xpath("//a[.=' Video Tutorials']");
    private final By ContactusButton = By.xpath("//a[.=' Contact us']");
    private final By HomePageLabel = By.cssSelector("h1  > span");
    private final By UserNameLabel = By.tagName("b");
    //Actions
    @Step("Navigate To Home Page")
    public NavigationBarComponent navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("BaseUrl_Web"));
        return this;
    }

    @Step("Click on Home Button")
    public NavigationBarComponent clickHomeButton() {
        driver.element().findElement(HomeButton).click();
        return this;
    }

    @Step("Click on Cart Button")
    public CartPage clickCartButton() {
        driver.element().findElement(CartButton).click();
        return new CartPage(driver);
    }


    @Step("Click on Signup_Login_Button ")
    public Signup_LoginPage clickLoginAndSignUpButton() {
        driver.element().findElement(Signup_Login_Button).click();
        return new Signup_LoginPage(driver);
    }

    @Step("Click on Api Testing Button")
    public ApiTestingPage clickApiTestingButton() {
        driver.element().findElement(ApiTestingButton).click();
        return new ApiTestingPage(driver);
    }

    @Step("Click on Product Button")
    public ProductsPage clickProductsButton() {
        driver.element().findElement(ProductsButton).click();
        return new ProductsPage(driver);
    }

    @Step("Click on TestCases Button")
    public TestCasesPage clickTestCasesButton() {
        driver.element().findElement(TestCasesButton).click();
        return new TestCasesPage(driver);
    }

    @Step("Click on Video Tutorials Button")
    public VideoTutorialsPage clickVideoTutorialsButton() {
        driver.element().findElement(VideoTutorialsButton).click();
        return new VideoTutorialsPage(driver);
    }

    @Step("Click on Contactus Button")
    public ContactUsPage clickContactusButton() {
        driver.element().findElement(ContactusButton).click();
        return new ContactUsPage(driver);
    }

    @Step("Click on Log Out Button")
    public LogOutPage LogOutButton() {
        driver.element().findElement(LogOutButton).click();
        return new LogOutPage(driver);
    }

    @Step("Click on Delete Account Button")
    public DeleteAccountPage DeleteAccountButton() {
        driver.element().findElement(DeleteAccountButton).click();
        return new DeleteAccountPage(driver);
    }

    //Validations
    @Step("Verify Home Page Label")
    public NavigationBarComponent VerifyHomePage() {
        driver.verification().isElementVisible(HomePageLabel);
        return this;
    }

    @Step("Verify user Label")
    public NavigationBarComponent VerifyUserLabel( String expectedName) {
        driver.verification().isElementVisible(UserNameLabel);
        String ActualName = driver.element().findElement(UserNameLabel).getText();
        driver.verification().Equals(ActualName , expectedName ,"Names do not match");
        return this;
    }

}