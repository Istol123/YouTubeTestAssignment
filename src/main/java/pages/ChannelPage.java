package pages;

import fragments.SignInPopUpFragment;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class ChannelPage extends BasePage{
    private final String SUBSCRIBE_BUTTON = "//button[@aria-label='Підписатися']";
    private final String CHANNEL_NAME = "//h1[@class='dynamicTextViewModelH1']";

    private final SignInPopUpFragment signInPopUpFragment;

    public ChannelPage(WebDriver driver){
        super(driver);
        this.signInPopUpFragment = new SignInPopUpFragment(driver);
    }

    public SignInPopUpFragment getSignInPopUpFragment() {
        return signInPopUpFragment;
    }

    @Step("Клікає на кнопку підписки")
    public ChannelPage clickSubscribeButton(){
        waitElementToBeClickable(SUBSCRIBE_BUTTON).click();
        return this;
    }

    @Step("Отримує назву каналу")
    public String getChannelName(){
        return waitElementIsVisible(CHANNEL_NAME).getText();
    }
}