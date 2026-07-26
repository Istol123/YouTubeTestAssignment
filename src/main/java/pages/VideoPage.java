package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class VideoPage extends BasePage{
    private final String CHANNEL_AVATAR = "//div[@id='owner']//yt-img-shadow";
    private final String CHANNEL_NAME = "//ytd-channel-name[@id='channel-name']//a";

    public VideoPage(WebDriver driver){
        super(driver);
    }

    @Step("Клікає на Аватарку власника відео")
    public void clickOnChannelAvater(){
        waitElementToBeClickable(CHANNEL_AVATAR).click();
    }

    @Step("Отримує назву каналу власника відео")
    public String getChannelName(){
        return waitElementIsVisible(CHANNEL_NAME).getText();
    }
}