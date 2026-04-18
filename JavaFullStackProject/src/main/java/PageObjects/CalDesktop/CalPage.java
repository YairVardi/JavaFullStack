package PageObjects.CalDesktop;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class CalPage {


    @FindBy(how = How.NAME, using = "Clear") public static WebElement btn_Clear;
    @FindBy(how = How.NAME, using = "One") public static WebElement btn_One;
    @FindBy(how = How.NAME, using = "Plus") public static WebElement btn_Plus;
    @FindBy(how = How.NAME, using = "Five") public  static WebElement btn_Five;
    @FindBy(how = How.NAME, using = "Equals") public  static WebElement btn_equals;

    @FindBy(how = How.XPATH, using = "//*[AutomationId='CalculatorResults") public static WebElement field_Result;


}
