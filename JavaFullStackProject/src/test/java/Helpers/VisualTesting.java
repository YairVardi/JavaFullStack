package Helpers;

import Utilities.CommonOps;
import Utilities.HelperMeth;
import org.testng.annotations.Test;

public class VisualTesting extends CommonOps
{

    @Test
    public void createScreenShot()
    {
        HelperMeth.takeElementScreenShoot(sauceDemoLogin.logoIMG,"logoIMG");

    }
}
