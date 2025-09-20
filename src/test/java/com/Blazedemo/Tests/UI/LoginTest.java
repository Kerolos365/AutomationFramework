package com.Blazedemo.Tests.UI;

import com.BlazeDemo.Apis.UserManagementApi;
import com.BlazeDemo.Pages.Components.NavigationBarComponent;
import com.BlazeDemo.Pages.Components.Signup_LoginPage;
import com.BlazeDemo.Utils.DataReader.JsonReader;
import com.BlazeDemo.Utils.WaitsAndTime.TimeManager;
import com.Blazedemo.Tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Demo")
@Feature("UI User Management")
@Story("User LOGIN")
@Severity(SeverityLevel.CRITICAL)
@Owner("KERO")
public class LoginTest extends BaseTest {
    @Description("Login with Valid Data")
    @Test
    public void ValidLogin() {
        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage();

        // preCondition is Create a user account (API instead of UI to speed up execution)
        String reusedEmail = TestData.getJsonData("LoginEmail") + TimeManager.getSimpleTimeStamp() + "@gmail.com";

        new UserManagementApi().CreateRegisterUserAccountMinimalDetails(
                TestData.getJsonData("SignUpName"),
                reusedEmail,
                TestData.getJsonData("LoginPassword"),
                TestData.getJsonData("FirstName"),
                TestData.getJsonData("LastName")
        ).VerifyUserIsCreated();

        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage()
                .enterLoginEmail(reusedEmail)
                .enterLoginPassword(TestData.getJsonData("LoginPassword"))
                .ClickLoginButton()
                .ValidationLoggingIn();
        new UserManagementApi().DeleteRegisterUserAccount(
                reusedEmail,
                TestData.getJsonData("LoginPassword")
        ).VerifyUserIsDeleted();

    }
    @Description("Login with InValid Data")
    @Test
    public void InValidLogin() {
        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage();

        // preCondition is Create a user account (API instead of UI to speed up execution)
        String reusedEmail = TestData.getJsonData("LoginEmail") + TimeManager.getSimpleTimeStamp() + "@gmail.com";

        new UserManagementApi().CreateRegisterUserAccountMinimalDetails(
                TestData.getJsonData("SignUpName"),
                reusedEmail,
                TestData.getJsonData("LoginPassword"),
                TestData.getJsonData("FirstName"),
                TestData.getJsonData("LastName")
        ).VerifyUserIsCreated();

        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage()
                .enterLoginEmail(reusedEmail)
                .enterLoginPassword(TestData.getJsonData("InvalidPass"))
                .ClickLoginButton()
                .VerifyLoginErrorMessage();
        new UserManagementApi().DeleteRegisterUserAccount(
                reusedEmail,
                TestData.getJsonData("LoginPassword")
        ).VerifyUserIsDeleted();

    }
@BeforeClass(alwaysRun = true)
    public void PreConditions() {
        TestData = new JsonReader("Login_Data");
    }
    @BeforeMethod
    public void SetUp() {
        // driver already created in BaseTest
        new NavigationBarComponent(driver).navigate();
    }

    @AfterMethod
    public void TearDown() {
        driver.quitDriver();
    }
}