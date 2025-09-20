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
public class RegisterTest extends BaseTest {
    @Description("Register with Valid Data")
    @Test
    public void ValidSignUp() {
        String reusedEmail = TestData.getJsonData("SignUpEmail") + TimeManager.getSimpleTimeStamp() + "@gmail.com";
        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage()
            .enterSignUpName(TestData.getJsonData("SignUpName"))
            .enterSignUpEmail(reusedEmail).ClickSignUpButton()
            .FillSignupForm(
                    TestData.getJsonData("TitleMale"),
                    TestData.getJsonData("FirstName"),
                    TestData.getJsonData("LastName"),
                    TestData.getJsonData("CompanyName"),
                    TestData.getJsonData("Address") ,
                    TestData.getJsonData("State"),
                    TestData.getJsonData("City"),
                    TestData.getJsonData("ZipCode"),
                    TestData.getJsonData("MobileNo"),
                    TestData.getJsonData("SignUpPassword"),
                    TestData.getJsonData("Address2"),
                    TestData.getJsonData("Country"),
                    TestData.getJsonData("Day"),
                    TestData.getJsonData("Month"),
                    TestData.getJsonData("Year"))
            .ClickOnCreateAccountButton().ValidationAccountIsCreated();
        new UserManagementApi().DeleteRegisterUserAccount(
                reusedEmail,
                TestData.getJsonData("LoginPassword")
        ).VerifyUserIsDeleted();
    }
    @Description("Register with InValid Data")
    @Test
    public void VerifyErrorMessageWhenAccountCreatedBefore() {
        // preCondition is Create a user account this time will use rest instead of ui to dec time of execution
        String reusedEmail = TestData.getJsonData("SignUpEmail") + TimeManager.getSimpleTimeStamp() + "@gmail.com";
        new UserManagementApi().CreateRegisterUserAccount(
                        TestData.getJsonData("SignUpName"),
                        reusedEmail,
                        TestData.getJsonData("SignUpPassword"),
                        TestData.getJsonData("TitleMale"),
                        TestData.getJsonData("Day"),
                        TestData.getJsonData("Month"),
                        TestData.getJsonData("Year"),
                        TestData.getJsonData("FirstName"),
                        TestData.getJsonData("LastName"),
                        TestData.getJsonData("CompanyName"),
                        TestData.getJsonData("Address") ,
                        TestData.getJsonData("Address2"),
                        TestData.getJsonData("Country"),
                        TestData.getJsonData("City"),
                        TestData.getJsonData("State"),
                        TestData.getJsonData("ZipCode"),
                        TestData.getJsonData("MobileNo")
                        )
                .VerifyUserIsCreated();
        new Signup_LoginPage(driver).navigateToLoginAndSignUpPage()
                .enterSignUpName(TestData.getJsonData("SignUpName")).enterSignUpEmail(reusedEmail)
                .ClickSignUpButton().VerifySignUpErrorMessage();
        new UserManagementApi().DeleteRegisterUserAccount(
                reusedEmail,
                TestData.getJsonData("LoginPassword")
        ).VerifyUserIsDeleted();
    }
    @BeforeClass(alwaysRun = true)
    public void PreConditions() {
        TestData = new JsonReader("Register_Data");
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