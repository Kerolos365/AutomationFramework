package com.BlazeDemo.Pages.Components;

import com.BlazeDemo.Drivers.GuiDriver;
import com.BlazeDemo.Utils.DataReader.PropertyReader;
import com.BlazeDemo.Utils.Logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {
    private GuiDriver driver;
    public NavigationBarComponent navigationBarComponent;

    public ProductsPage(GuiDriver driver) {
        this.driver = driver;
        this.navigationBarComponent = new NavigationBarComponent(driver);
    }
    //variables
    private final String ProductsEndPoint = "/products";

    //Locators
    private final By SearchField = By.id("search_product");
    private final By SearchButton = By.id("submit_search");
    private final By ProductAddedToCartSuccMessage = By.xpath("//div[@class='modal-body']");
    private final By ContinueShoppingButton = By.xpath("//button[@data-dismiss='modal']");
    private final By ViewCartButton = By.xpath("//u[.='View Cart']");


    //dynamic Locator
    private By ProductName ( String productName){
        return  By.xpath("//div[@class='overlay-content']//p[.='"+productName+"']");
    }
    private By ProductPrice ( String productName){
        return  By.xpath("//div[@class='overlay-content']/p[.='"+productName+"']//preceding-sibling::h2");
    }
    private By HoverOnProduct (String productName){
        return  By.xpath("//div[@class='productinfo text-center'] /p[.'"+productName+"']");
    }
    private By AddToCartButton (String productName){
        return  By.xpath("//div[@class='productinfo text-center']/p[.='"+productName+"']//following-sibling::a");
    }
    private By ViewProduct (String productName){
        return  By.xpath("//p[.='"+productName+"']//following::div[@class='choose'][1]");
    }

    //Actions
    @Step("Navigate to products page")
    public ProductsPage navigateToProductsPage() {
        driver.browser().navigateTo(PropertyReader.getProperty("BaseUrl_Web") +ProductsEndPoint);
        return this;
    }
    @Step("Search on product by name")
    public ProductsPage searchProduct(String productName) {
        driver.element().type(SearchField, productName).click(SearchButton);
        return this;
    }
    @Step("Click on Add To cart for a product")
    public ProductsPage clickAddToCartButton(String productName) {
        driver.element().hover(HoverOnProduct(productName)).click(AddToCartButton(productName));
        return this;
    }

    @Step("Click on View product")
    public ProductsDetailsPage clickViewProduct(String productName) {
        driver.element().click(ViewProduct(productName));
        return new ProductsDetailsPage(driver);
    }

    @Step("Click on View Cart")
    public ProductsPage ViewCartButton() {
        driver.element().click(ViewCartButton);
        return this;
    }

    @Step("Click on continue shopping")
    public ProductsPage ContinueShoppingButton() {
        driver.element().click(ContinueShoppingButton);
        return this;
    }


    //Validations
    @Step("Validate Adding Product To Cart ")
    public ProductsPage ValidationAddingProductToCart () {
        driver.verification().isElementVisible(ProductAddedToCartSuccMessage);
        return this;
    }
    @Step("Validate Product Details ")
    public ProductsPage ValidationProductDetails ( String productName , String productPrice ) {
        String ActualProductName = driver.element().getText(ProductName(productName));
        String ActualProductPrice = driver.element().getText(ProductPrice(productName));
        LogsManager.info( ActualProductPrice + " : " + ActualProductPrice , ActualProductName + " : " + ActualProductName);
        driver.validation().Equals(ActualProductName , productName , "your search got wrong product");
        driver.validation().Equals(ActualProductPrice , productPrice , "your search got wrong product");
        return this;
    }

}