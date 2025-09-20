package com.Blazedemo.Tests.UI;

import com.BlazeDemo.Pages.Components.NavigationBarComponent;
import com.BlazeDemo.Pages.Components.ProductsPage;
import com.BlazeDemo.Utils.DataReader.JsonReader;
import com.BlazeDemo.Utils.DataReader.PropertyReader;
import com.Blazedemo.Tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("Automation Demo")
@Feature("UI Products Management")
@Story("Products LOGIN")
@Severity(SeverityLevel.CRITICAL)
@Owner("KERO")
public class ProductsTest extends BaseTest {

    @Description ("Search for a product")
    @Test
    public void searchProductWithoutLogin() {
        new ProductsPage(driver).navigateToProductsPage()
                .searchProduct(TestData.getJsonData("SearchedProduct.ProductName"))
                .ValidationProductDetails(
                        TestData.getJsonData("SearchedProduct.ProductName"),
                        TestData.getJsonData("SearchedProduct.Price")
                        );
    }


    @Description ("Add product Without Login")
    @Test
    public void addProductWithoutLogin() {
        new ProductsPage(driver).navigateToProductsPage()
                .clickAddToCartButton(TestData.getJsonData("Product1.ProductName"))
                .ValidationAddingProductToCart();
    }


    @BeforeClass(alwaysRun = true)
    public void PreConditions() {
        TestData = new JsonReader("Products_Data");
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

//zbtt el locators f product page