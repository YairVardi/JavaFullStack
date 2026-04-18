package SanityTest;

import Extensions.verifications;
import Utilities.CommonOps;
import WorkFlows.Electronflows;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utilities.Listeners.class)


public class ElectronDemo extends CommonOps {
    @Test(description = "Test01 - Verify Screen Resolution")
    @Description("Verify screen resolution from app")

    public void Test01_BuyProduct() {
        Electronflows.getscreeninfo();
        verifications.txt_inElement(ElectronMainPage.field_screen_info,"Your screen is:1280px x 720px");
    }
}
