package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class YourInfoPage
{
    @FindBy (how = How.ID,using = "first-name") public WebElement txtFirstName;
    @FindBy (how = How.ID,using = "last-name") public WebElement txtLastName;
    @FindBy (how = How.ID,using = "postal-code") public WebElement txtPostalCode;
    @FindBy (how = How.XPATH,using = "//input[@id='continue']") public WebElement btnContinue;
}
