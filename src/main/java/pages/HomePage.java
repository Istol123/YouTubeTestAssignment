package pages;

import fragments.CookieFragment;
import fragments.HeaderFragment;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
    private final static String BASE_URL = "https://www.youtube.com/";

    private final CookieFragment cookieFragment;
    private final HeaderFragment headerFragment;

    public HomePage(WebDriver driver){
        super(driver);
        this.headerFragment = new HeaderFragment(driver);
        this.cookieFragment = new CookieFragment(driver);
    }

    public HeaderFragment getHeaderFragment() {
        return headerFragment;
    }

    public CookieFragment getCookieFragment() {
        return cookieFragment;
    }

    @Step("Відкриває головну сторінку")
    public HomePage openHomePage(){
        driver.get(BASE_URL);
        return this;
    }
}