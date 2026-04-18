package Utilities;

import org.openqa.selenium.support.PageFactory;

public class MangePages extends Base
{
    public static void init()
    {
        // Web Page Objects
        sauceDemoLogin = PageFactory.initElements(driver, PageObjects.OpenSource.loginPage.class);
        sauceDemoProducts = PageFactory.initElements(driver, PageObjects.OpenSource.productsPage.class);
        sauceYourCart = PageFactory.initElements(driver, PageObjects.OpenSource.yourCartPage.class);
        sauceYourInfo = PageFactory.initElements(driver, PageObjects.OpenSource.YourInfoPage.class);
        sauceOverview = PageFactory.initElements(driver, PageObjects.OpenSource.overviewPage.class);
        sauceFinish = PageFactory.initElements(driver, PageObjects.OpenSource.finishPage.class);
        sauceDemoMainMenu = PageFactory.initElements(driver, PageObjects.OpenSource.mainMenu.class);

        // Other Platform Page Objects
        appmainPage = PageFactory.initElements(driver, PageObjects.MortgageCalac.mainPage.class);
        ElectronMainPage = PageFactory.initElements(driver, PageObjects.Electron.ElectronMainPage.class);
        CalculatorPage = PageFactory.initElements(driver, PageObjects.CalDesktop.CalPage.class);
    }
}
