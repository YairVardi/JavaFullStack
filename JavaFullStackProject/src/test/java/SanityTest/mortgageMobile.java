package SanityTest;

import Extensions.verifications;
import Utilities.CommonOps;
import WorkFlows.MobileFlows;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utilities.Listeners.class)


public class mortgageMobile extends CommonOps
{
    @Test(description = "Test01 - Verify Mortgage")
    @Description("Test Description: Fill in Mortgage fields and calculate repayment")

    public void Test01_login()
    {
        MobileFlows.login("1000","3","4");
        verifications.txt_inElement(appmainPage.txt_RePayment, "£30.03");
    }
}
