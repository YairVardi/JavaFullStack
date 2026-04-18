package Extensions;

import Utilities.CommonOps;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.coordinates.WebDriverCoordsProvider;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class verifications extends CommonOps {
    @Step("Verify Text in Element")
    public static void txt_inElement(WebElement elem, String expectedValue) {
        // Original implementation: exact match
        Assert.assertEquals(elem.getText(), expectedValue);
    }

    @Step("Verify Element Attribute")
    public static void verifyElementAttribute(WebElement elem, String attribute, String expectedValue) {
        Assert.assertEquals(elem.getAttribute(attribute), expectedValue);
    }

    @Step("Verify Elemnent Visually")
    public static void visualElement(WebElement imageElement, String expectedImageName) {
        BufferedImage expectedImage = null;
        try {
            expectedImage = ImageIO.read(new File(getData("ImageRepo") + expectedImageName + ".png"));
        } catch (Exception e) {
            System.out.println("Error reading Image File" + e);
        }
        Screenshot imageScreenShot = new AShot().coordsProvider(new WebDriverCoordsProvider()).takeScreenshot(driver, imageElement);
        BufferedImage actualImage = imageScreenShot.getImage();
        diff = imageDiffer.makeDiff(actualImage, expectedImage);
        Assert.assertFalse(diff.hasDiff(), "Images Are Not The Same");
    }

    @Step("Verify Text with Text")
    public static void text(String actualText, String expectedText) {
        Assert.assertEquals(actualText, expectedText);
    }
}
