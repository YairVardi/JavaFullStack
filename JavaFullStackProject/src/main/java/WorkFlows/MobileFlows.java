package WorkFlows;

import Extensions.uiActions;
import Utilities.CommonOps;
import io.qameta.allure.Step;

public class MobileFlows extends CommonOps
{
    @Step("FIll in Form and Calculate Mortgage")
    public static void login(String amount, String term,String rate)
    {
        uiActions.updateText(appmainPage.txt_Amount, amount);
        uiActions.updateText(appmainPage.txt_Term, term);
        uiActions.updateText(appmainPage.txt_Rate, rate);
        uiActions.click(appmainPage.btn_Calculate);
    }
}
