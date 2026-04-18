package WorkFlows;

import Extensions.uiActions;
import PageObjects.CalDesktop.CalPage;
import io.qameta.allure.Step;

public class CalFlows {
    @Step("Calculate Addition")
    public static void CalculateAddition()
    {

        uiActions.click(CalPage.btn_Clear);
        uiActions.click(CalPage.btn_One);
        uiActions.click(CalPage.btn_Plus);
        uiActions.click(CalPage.btn_Five);
        uiActions.click(CalPage.btn_equals);


    }
}
