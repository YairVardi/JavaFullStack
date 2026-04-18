package WorkFlows;

import Extensions.uiActions;
import Utilities.CommonOps;
import io.qameta.allure.Step;

public class Electronflows extends CommonOps {
    @Step("click windows button")
    public static void getscreeninfo()
    {
        uiActions.click(ElectronMainPage.btn_windows);
        uiActions.click(ElectronMainPage.btn_info);
        uiActions.click(ElectronMainPage.btn_demo_toggle);
        uiActions.click(ElectronMainPage.btn_screen_info);
    }
}