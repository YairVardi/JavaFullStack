package Utilities;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners extends CommonOps implements ITestListener

{
    public void onStart(ITestContext execution)
    {
        System.out.println("------------ Starting Execution ------------");
    }

    public void onFinish(ITestContext execution)
    {
        System.out.println("------------ Ending Execution ------------");
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult arg0)
    {
        // TODO Auto-generated method stub
    }

    public void onTestSkipped(ITestResult test)
    {
        // TODO Auto-generated method stub
    }

    public void onTestStart(ITestResult test)
    {
        System.out.println("------------  Starting Test: " + test.getName() + "  ------------");
     }

    public void onTestSuccess(ITestResult test)
    {
        System.out.println("------------ Test: " + test.getName() + " Passed ------------" + test.getName());
    }

    public void onTestFailure(ITestResult test)
    {
        System.out.println("------------ Test "  + test.getName() + " Failed, ------------");
        if (!getData("PlatformName").equalsIgnoreCase("api"))
            SaveScreenShoot();
    }

    @Attachment(value = "Page Screen-Shot",type = "image/img")
    public byte[] SaveScreenShoot()
    {
        return ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
    }
}

