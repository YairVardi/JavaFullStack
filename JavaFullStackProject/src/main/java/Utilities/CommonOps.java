package Utilities;

// Appium and Selenium imports
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.windows.WindowsDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CommonOps extends Base {

    public static String getData(String nodeName) {
        DocumentBuilder dBuilder;
        Document doc = null;
        File fXmlFile = new File("./Configuration/DataConfig.xml");
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        try {
            dBuilder = dbFactory.newDocumentBuilder();
            doc = dBuilder.parse(fXmlFile);
        } catch (Exception e) {
            System.out.println("Exception in reading XML file: " + e);
        }
        if (doc != null) {
            doc.getDocumentElement().normalize();
        }
        if (doc == null || doc.getElementsByTagName(nodeName).getLength() == 0) {
            throw new RuntimeException("Missing configuration node: " + nodeName);
        }
        return doc.getElementsByTagName(nodeName).item(0).getTextContent().trim();
    }

    public void initBrowser(String browserType) {
        if (browserType.equalsIgnoreCase("chrome"))
            driver = initChromeDriver();
        else if (browserType.equalsIgnoreCase("Firefox"))
            driver = initFFDriver();
        else if (browserType.equalsIgnoreCase("IE"))
            driver = initIEDriver();
        else
            throw new RuntimeException("Invalid platform name stated");

        driver.get(getData("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
        action = new Actions(driver);
    }

    public void initAPI() {
        RestAssured.baseURI = getData("url_api");
        httpRequest = RestAssured.given().auth().preemptive().basic(getData("user"), getData("password"));
    }

    public void initElectron() {
        System.setProperty("webdriver.chrome.driver", getData("ElectronDriverPath"));
        ChromeOptions opt = new ChromeOptions();
        opt.setBinary(getData("ElectronAppPath"));
        driver = new ChromeDriver(opt);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
        action = new Actions(driver);
    }

    public void initDesktop() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:app", getData("CalculatorAPP"));
        try {
            driver = new WindowsDriver(new URL(getData("WindowsServer")), capabilities);
        } catch (MalformedURLException e) {
            System.out.println("Can not connect to Appium server, see detail" + e);
        }
    }

    public static WebDriver initChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito"); // Added Incognito mode
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.addArguments("--start-maximized");

        // Disable password save popup
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        return new ChromeDriver(options);
    }

    public static WebDriver initFFDriver() {
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver();
    }

    public static WebDriver initIEDriver() {
        WebDriverManager.iedriver().setup();
        return new InternetExplorerDriver();
    }

    public static void initMobile() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("appium:udid", getData("UDID"));
        options.setCapability("appium:appPackage", getData("AppPackage"));
        options.setCapability("appium:appActivity", getData("AppActivity"));
        try {
            driver = new AndroidDriver(new URL(getData("Appiumserver") + "/wd/hub"), options);
        } catch (MalformedURLException e) {
            System.out.println("Can not Connect to Appium, See Details:" + e);
        }
        if (driver != null) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
            wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(getData("Timeout"))));
        }
    }

    @BeforeClass
    public void StartSession() {
        String platform = getData("PlatformName");
        if (platform.equalsIgnoreCase("web"))
            initBrowser(getData("BrowserName"));
        else if (platform.equalsIgnoreCase("Mobile"))
            initMobile();
        else if (platform.equalsIgnoreCase("api"))
            initAPI();
        else if (platform.equalsIgnoreCase("electron"))
            initElectron();
        else if (platform.equalsIgnoreCase("desktop"))
            initDesktop();
        else
            throw new RuntimeException(("Invalid platform name stated"));

        if (driver != null) {
            MangePages.init();
        }
    }

    @AfterMethod
    public void afterMethod() {
        //if(getData("PlatformName").equalsIgnoreCase("web"))
        //  driver.get(getData("url"));
    }

    @AfterClass
    public void CloseSession() {
        if (!getData("PlatformName").equalsIgnoreCase("api")) {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
