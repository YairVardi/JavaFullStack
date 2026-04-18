package Utilities;

import org.openqa.selenium.WebElement;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.coordinates.WebDriverCoordsProvider;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class HelperMeth extends CommonOps
{
    public static void takeElementScreenShoot(WebElement imageElement,String imageName)
    {
        imageScreenShots = new AShot().coordsProvider(new WebDriverCoordsProvider()).takeScreenshot(driver,imageElement);
        try
        {
            ImageIO.write(imageScreenShots.getImage(),"png",new File
                    ("./imageRepository/"+imageName+".png"));
        }
        catch (IOException e)
        {
            System.out.println("Error writing image file,see details"+ e);
        }

    }
}
