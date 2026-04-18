package Utilities;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

public class Base {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Actions action;
    public static Screenshot imageScreenShots;
    public static ImageDiffer imageDiffer=new ImageDiffer();
    public static ImageDiff diff;
    public static DesiredCapabilities dc = new DesiredCapabilities();

    // Page Objects - Web
    public static PageObjects.OpenSource.loginPage sauceDemoLogin;
    public static PageObjects.OpenSource.productsPage sauceDemoProducts;
    public static PageObjects.OpenSource.yourCartPage sauceYourCart;
    public static PageObjects.OpenSource.YourInfoPage sauceYourInfo;
    public static PageObjects.OpenSource.overviewPage sauceOverview;
    public static PageObjects.OpenSource.finishPage sauceFinish;
    public static PageObjects.OpenSource.mainMenu sauceDemoMainMenu;

    // Page Objects - Other Platforms
    public static PageObjects.MortgageCalac.mainPage appmainPage;
    public static PageObjects.Electron.ElectronMainPage ElectronMainPage;
    public static PageObjects.CalDesktop.CalPage CalculatorPage;

    // API Objects
    public static RequestSpecification httpRequest;
    public static Response response;
    public static JSONObject requestParams = new JSONObject();
    public static JsonPath jp;
}
