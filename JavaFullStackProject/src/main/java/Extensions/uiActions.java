package Extensions;

import Utilities.CommonOps;
import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class uiActions extends CommonOps
{
    @Step ("Click On Element")
    public static void click(WebElement elem)

    {
        if (wait != null)
        wait.until(ExpectedConditions.elementToBeClickable(elem));
        elem.click();
    }

    @Step ("Update Text on Element")
    public static void updateText (WebElement elem,String value)

    {
        if (wait != null)
        wait.until((ExpectedConditions.visibilityOf(elem)));
        elem.clear();
        elem.sendKeys(value);
    }

    public static void
    updateDropDown(WebElement elem,String value)
    {
        if (wait != null)
        wait.until((ExpectedConditions.visibilityOf(elem)));
        Select myValue = new Select(elem);
        myValue.selectByVisibleText(value);
    }

    @Step ("Mouse Hover to Element")
    public static void mouseHoverElement(WebElement elem1,WebElement elem2,WebElement elem3)
    {
        action.moveToElement(elem1).moveToElement(elem2).moveToElement(elem3).click().build().perform();
    }

    @Step ("Pop up Element")
    public static void popUpElement(WebElement elem)
    {
        Alert popup=driver.switchTo().alert();
        popup.accept();
    }


}
