package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class overviewPage
{
    @FindBy (how = How.XPATH,using = "//div[@class='inventory_item_name']") public WebElement
    verifyItem;
    @FindBy (how =How.XPATH,using = "//button[@id='finish']") public WebElement
    btnFinish;
}
