package SanityTest;

import Extensions.verifications;
import PageObjects.CalDesktop.CalPage;
import Utilities.CommonOps;
import WorkFlows.CalFlows;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utilities.Listeners.class)


public class CalculatorDesktop extends CommonOps
{
    @Test(description = "Test01 - Verify Addition Command")
    @Description("Test Description:Verify Addition Command in Calculator")

    public void Test01_Addition()
    {
        CalFlows.CalculateAddition();
        verifications.txt_inElement(CalPage.field_Result,"6");
    }
}