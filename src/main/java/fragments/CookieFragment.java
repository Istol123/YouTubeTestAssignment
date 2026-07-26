package fragments;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class CookieFragment extends BasePage {
    private final String DISMISS_COOKIES_BUTTON = "//button[contains(@aria-label, 'Заборонити')]";
    private final String COOKIE_POPUP = "//tp-yt-paper-dialog[@id='dialog']";

    public CookieFragment(WebDriver driver){
        super(driver);
    }

    @Step("Закриття попапу кукі")
    public CookieFragment dismissCookies(){
        try {
            waitElementIsVisible(COOKIE_POPUP);
            scrollToElement(DISMISS_COOKIES_BUTTON);
            waitElementToBeClickable(DISMISS_COOKIES_BUTTON).click();
            waitElementInvisible(COOKIE_POPUP);
        } catch (Exception e) {
            System.out.println("Кукі поп ап не з'явився");
        }
        return this;
    }
}