package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class BasePage {
    protected WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    public WebElement waitElementIsVisible(String locator) {
        return wait.until(visibilityOfElementLocated(By.xpath(locator)));
    }

    public boolean waitElementInvisible(String locator) {
        return wait.until(invisibilityOfElementLocated(By.xpath(locator)));
    }

    public WebElement waitElementToBeClickable(String locator) {
        return wait.until(elementToBeClickable(By.xpath(locator)));
    }

    public void scrollToElement(String locator) {
        WebElement element = waitElementIsVisible(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public String getPageTitle(){
       return driver.getTitle();
    }
}