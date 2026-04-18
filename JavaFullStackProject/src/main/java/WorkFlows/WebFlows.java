package WorkFlows;

import Extensions.uiActions;
import PageObjects.OpenSource.mainMenu;
import Utilities.CommonOps;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WebFlows extends CommonOps
{
    @Step ("Login OpenSource")
    public static void login(String user, String pass)
    {
        uiActions.updateText(sauceDemoLogin.txt_userName, user);
        uiActions.updateText(sauceDemoLogin.txt_Password, pass);
        uiActions.click(sauceDemoLogin.btn_login);
    }

    @Step("Add To Cart and verify")
    public static void addToCart(String firstName,String lastName,String postalCode)
    {
        // Wait for elements to be clickable/visible before interacting
        wait.until(ExpectedConditions.elementToBeClickable(sauceDemoProducts.BackpackAddCart));
        uiActions.click(sauceDemoProducts.BackpackAddCart);

        wait.until(ExpectedConditions.elementToBeClickable(sauceDemoProducts.btnCart));
        uiActions.click(sauceDemoProducts.btnCart);

        wait.until(ExpectedConditions.elementToBeClickable(sauceYourCart.btnCheckout));
        uiActions.click(sauceYourCart.btnCheckout);

        wait.until(ExpectedConditions.visibilityOf(sauceYourInfo.txtFirstName));
        uiActions.updateText(sauceYourInfo.txtFirstName,firstName);
        uiActions.updateText(sauceYourInfo.txtLastName,lastName);
        uiActions.updateText(sauceYourInfo.txtPostalCode,postalCode);

        wait.until(ExpectedConditions.elementToBeClickable(sauceYourInfo.btnContinue));
        uiActions.click(sauceYourInfo.btnContinue);
    }

    @Step ("Logout")
    public static void logOut()
    {
        wait.until(ExpectedConditions.elementToBeClickable(sauceFinish.btnMainMenu));
        uiActions.click(sauceFinish.btnMainMenu);
        wait.until(ExpectedConditions.elementToBeClickable(mainMenu.btnLogOut));
        uiActions.click(mainMenu.btnLogOut);
    }
}
