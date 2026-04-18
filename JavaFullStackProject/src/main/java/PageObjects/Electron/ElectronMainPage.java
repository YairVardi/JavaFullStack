package PageObjects.Electron;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ElectronMainPage
{
    @FindBy(how = How.ID,using = "button-windows") public WebElement btn_windows;
    @FindBy(how = How.ID,using = "button-app-sys-information") public WebElement btn_info;
    @FindBy(how = How.ID,using = "app-sys-information-section") public WebElement btn_demo_toggle;
    @FindBy(how = How.ID,using = "screen-info") public WebElement btn_screen_info;
    @FindBy(how = How.ID,using = "got-screen-info") public WebElement field_screen_info;




}
