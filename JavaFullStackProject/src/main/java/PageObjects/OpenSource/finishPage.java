package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class finishPage
{
    @FindBy(how = How.XPATH,using = "//h2[@class='complete-header']") public WebElement completeHeader;
    @FindBy(how = How.CLASS_NAME,using = "bm-burger-button") public static WebElement btnMainMenu;
}
