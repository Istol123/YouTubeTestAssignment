package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {
    private final String VIDEO_THUMBNAILS = "//a[@id='video-title' and contains(@href, '/watch')]";

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    @Step("Скролить до відео по індексу")
    public SearchPage scrollToVideoByIndex(int index) {
        scrollToElement(String.format("(%s)[%d]",VIDEO_THUMBNAILS, index));
        return this;
    }

    @Step("Клікає на відео по індексу")
    public SearchPage clickOnThumbnailByIndex(int index) {
        waitElementToBeClickable(String.format("(%s)[%d]",VIDEO_THUMBNAILS, index)).click();
        return this;
    }
}