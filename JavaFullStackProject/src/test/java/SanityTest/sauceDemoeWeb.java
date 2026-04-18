package SanityTest;

import Extensions.uiActions;
import Extensions.verifications;
import Utilities.CommonOps;
import WorkFlows.WebFlows;
import io.qameta.allure.Description;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Utilities.Listeners.class)
public class sauceDemoeWeb extends CommonOps {

    private void openLoginPage() {
        driver.get(getData("url"));
    }

    private void loginAsUser(String userName) {
        openLoginPage();
        WebFlows.login(userName, "secret_sauce");
        wait.until(ExpectedConditions.visibilityOf(sauceDemoProducts.ProductsLabel));
    }

    private void loginAsStandardUser() {
        loginAsUser("standard_user");
    }

    @Test(description = "Test01 - Login to OpenSource")
    @Description("Login to OpenSource Web Application")
    public void Test01_login() {
        loginAsStandardUser();
        verifications.txt_inElement(sauceDemoProducts.ProductsLabel, "Products");
    }

    @Test(description = "Test02 - Buy Sauce Lacs Backpack")
    @Description("Buy and verify BackPack")
    public void Test02_BuyProduct() {
        loginAsStandardUser();
        WebFlows.addToCart("Yair", "Var", "83842");
        wait.until(ExpectedConditions.visibilityOf(sauceOverview.verifyItem));
        verifications.txt_inElement(sauceOverview.verifyItem, "Sauce Labs Backpack");
        uiActions.click(sauceOverview.btnFinish);
        wait.until(ExpectedConditions.visibilityOf(sauceFinish.completeHeader));
        verifications.txt_inElement(sauceFinish.completeHeader, "Thank you for your order!");
    }

    @Test(description = "Test03 - Log Out")
    @Description("Log out from SauceDemo Web")
    public void Test03_Logout() {
        loginAsStandardUser();
        WebFlows.logOut();
        wait.until(ExpectedConditions.visibilityOf(sauceDemoLogin.verifytxt));
        // Using Assert.assertTrue directly in the test for the 'contains' logic
        Assert.assertTrue(sauceDemoLogin.verifytxt.getText().contains("Accepted usernames are:"));
    }

    @Test(description = "Test 04: Verify error message for locked out user")
    @Description("This test attempts to login with a locked out user and verifies the error message.")
    public void test04_verifyLockedOutUserErrorMessage() {
        openLoginPage();
        WebFlows.login("locked_out_user", "secret_sauce");
        wait.until(ExpectedConditions.visibilityOf(sauceDemoLogin.error_message));
        verifications.txt_inElement(sauceDemoLogin.error_message, "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(description = "Test 05: Verify locked out user remains on login page")
    @Description("This test attempts to login with a locked out user and verifies the URL has not changed.")
    public void test05_verifyLockedOutUserStaysOnLoginPage() {
        openLoginPage();
        String initialUrl = driver.getCurrentUrl();
        WebFlows.login("locked_out_user", "secret_sauce");
        String afterLoginUrl = driver.getCurrentUrl();
        verifications.text(afterLoginUrl, initialUrl);
    }

    @Test(description = "Test 06: Sort products by Name (Z to A)")
    @Description("This test sorts the products by name from Z to A and verifies the first item.")
    public void test06_sortByNameZtoA() {
        loginAsStandardUser();
        Select dropdown = new Select(sauceDemoProducts.dropdown_sort);
        dropdown.selectByVisibleText("Name (Z to A)");
        wait.until(ExpectedConditions.visibilityOf(sauceDemoProducts.first_item_after_sort_za));
        verifications.txt_inElement(sauceDemoProducts.first_item_after_sort_za, "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(description = "Test 07: Login with error_user")
    @Description("This test logs in with error_user and verifies the products page is displayed.")
    public void test07_loginWithErrorUser() {
        loginAsUser("error_user");
        verifications.txt_inElement(sauceDemoProducts.ProductsLabel, "Products");
    }

    @Test(description = "Test 08: Verify checkout error with error_user")
    @Description("This test logs in with error_user, verifies the last name field stays empty, and confirms checkout does not complete.")
    public void test08_checkoutWithErrorUser() {
        loginAsUser("error_user");
        uiActions.click(sauceDemoProducts.BackpackAddCart);
        uiActions.click(sauceDemoProducts.btnCart);
        uiActions.click(sauceYourCart.btnCheckout);

        wait.until(ExpectedConditions.visibilityOf(sauceYourInfo.txtFirstName));
        uiActions.updateText(sauceYourInfo.txtFirstName, "Yair");
        uiActions.updateText(sauceYourInfo.txtLastName, "Vardi");
        Assert.assertEquals(
                sauceYourInfo.txtLastName.getAttribute("value"),
                "",
                "Expected last name field to remain empty for error_user"

        );
        uiActions.updateText(sauceYourInfo.txtPostalCode, "83842");
        uiActions.click(sauceYourInfo.btnContinue);

        wait.until(ExpectedConditions.visibilityOf(sauceOverview.verifyItem));
        verifications.txt_inElement(sauceOverview.verifyItem, "Sauce Labs Backpack");
        uiActions.click(sauceOverview.btnFinish);
        wait.until(ExpectedConditions.visibilityOf(sauceOverview.btnFinish));
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two"),
                "Expected to remain on checkout overview page after clicking Finish with error_user"
        );
        Assert.assertFalse(
                driver.getCurrentUrl().contains("checkout-complete"),
                "Order should not reach the checkout complete page for error_user"
        );
        Assert.assertFalse(
                driver.getPageSource().contains("Thank you for your order!"),
                "Success message should not be shown for error_user"
        );
    }

    // @Test(description = "Test04 - Verify Logo")
    // @Description("Verify Logo Image after Log Out")
    // public void Test04_VerifyLogoImage()
    // {verifications.visualElement(sauceDemoLogin.logoIMG,"logoIMG");}
}
