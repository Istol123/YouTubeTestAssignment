package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners({utils.TestListeners.class})
public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    public WebDriver getDriver() {
        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("tearDown: driver = " + driver);
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("Driver quit");
            } catch (Exception e) {
                System.err.println("Не вдалося закрити драйвер: " + e.getMessage());
            }
        } else {
            System.err.println("Driver був null — нічого не закриваємо");
        }
    }
}