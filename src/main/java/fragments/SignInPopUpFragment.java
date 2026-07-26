package fragments;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class SignInPopUpFragment extends BasePage {
    private final String SIGN_IN_BUTTON = "//ytd-button-renderer[@id='button']";

    public SignInPopUpFragment(WebDriver driver){
        super(driver);
    }

    @Step("Отримує тест з кнопки Увійти")
    public String getSignInButtonText() {
        return waitElementIsVisible(SIGN_IN_BUTTON).getText();
    }
}