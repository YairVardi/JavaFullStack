package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class mainMenu
{
    @FindBy (how = How.XPATH,using = "//a[@id='inventory_sidebar_link']") public WebElement btnAllItems;
    @FindBy (how = How.XPATH,using = "//a[@id='logout_sidebar_link']") public static WebElement btnLogOut;
}
