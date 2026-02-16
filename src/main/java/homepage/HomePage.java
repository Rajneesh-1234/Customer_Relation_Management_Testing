package homepage;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage {

    /* ================== HEADER ==================*/
    @FindBy(xpath = "//a[@class='navbar-brand']")
    private WebElement logo;

    @FindBy(linkText = "Category")
    private WebElement category;

    @FindBy(linkText = "Products")
    private WebElement products;

    @FindBy(linkText = "Login")
    private WebElement login;

    @FindBy(linkText = "Register")
    private WebElement register;

    /* ================== SEARCH ==================*/
    @FindBy(name = "search")
    private WebElement searchBox;

    @FindBy(xpath = "//button[text()='Search']")
    private WebElement searchButton;

    /*================== PRODUCT CARDS ==================*/
    @FindBy(className = "product-card")
    private List<WebElement> allProducts;

    @FindBy(xpath = "//button[text()='Add to Cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//button[text()='Buy Now']")
    private List<WebElement> buyNowButtons;

    // ================== CONSTRUCTOR ==================
    public HomePage(WebDriver driver) {
        super(driver);

        System.out.println("Page Title: " + driver.getTitle());

        checkVisible("Logo", logo);
        checkVisible("Category", category);
        checkVisible("Products", products);
        checkVisible("Login", login);
        checkVisible("Register", register);
        checkVisible("Search Box", searchBox);
        checkVisible("Search Button", searchButton);

        countElements("Total Products", allProducts);
        countElements("Add To Cart Buttons", addToCartButtons);
        countElements("Buy Now Buttons", buyNowButtons);
    }

    /* ================== COMMON METHODS ==================*/
    private void checkVisible(String elementName, WebElement element) {
        if (element.isDisplayed()) {
            System.out.println(elementName + " is visible");
        } else {
            System.out.println(elementName + " is NOT visible");
        }
    }

    private void countElements(String elementName, List<WebElement> elements) {
        System.out.println(elementName + " count = " + elements.size());
    }
}
