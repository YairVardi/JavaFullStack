package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class productsPage
{
    @FindBy (how = How.XPATH,using = "//span[@class='title']")
    public WebElement ProductsLabel;

    @FindBy (how=How.ID,using = "add-to-cart-sauce-labs-backpack")
    public WebElement BackpackAddCart;

    @FindBy(how = How.XPATH,using = "//a[@class='shopping_cart_link']")
    public  WebElement btnCart;

    @FindBy (how = How.XPATH,using = "//a[@id='item_4_img_link']//img[@class='inventory_item_img']")
    public WebElement BackpackIMG;

    // Added for new tests
    @FindBy(how = How.CLASS_NAME, using = "product_sort_container")
    public WebElement dropdown_sort;

    @FindBy(how = How.XPATH, using = "//div[text()='Test.allTheThings() T-Shirt (Red)']")
    public WebElement first_item_after_sort_za;

    @FindBy(how = How.XPATH, using = "//div[text()='Sauce Labs Fleece Jacket']/ancestor::div[@class='inventory_item']//img")
    public WebElement fleece_jacket_image;
}
