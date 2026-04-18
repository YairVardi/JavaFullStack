package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class yourCartPage
{
    @FindBy
            (how = How.XPATH,using = "//button[@id='checkout']") public WebElement btnCheckout;

}
