package PageObjects.OpenSource;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class loginPage
{
    @FindBy(how = How.ID, using = "user-name")
    public WebElement txt_userName;

    @FindBy(how = How.ID, using = "password")
    public WebElement txt_Password;

    @FindBy(how = How.ID, using = "login-button")
    public WebElement btn_login;

    @FindBy(how = How.ID, using = "login_credentials")
    public WebElement verifytxt;

    @FindBy (how = How.XPATH, using = "//div[@class='bot_column']")
    public WebElement imgbot;

    @FindBy(how = How.CLASS_NAME, using = "login_logo")
    public WebElement logoIMG;

    // Added for the locked_out_user tests
    @FindBy(how = How.CSS, using = "h3[data-test='error']")
    public WebElement error_message;
}
