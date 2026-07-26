package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;

import java.io.ByteArrayInputStream;
import java.io.File;

public class TestListeners implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== СТАРТ ТЕСТОВОЇ СЕСІЇ: " + context.getName() + " ===");
        clearScreenshotsFolder();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[ПОМ    ИЛКА] Тест впав: " + result.getMethod().getMethodName());

        try {
            Object testClass = result.getInstance();

            if (testClass instanceof BaseTest) {
                WebDriver driver = ((BaseTest) testClass).getDriver();
                if (driver != null) {
                    byte[] screenshot = takeScreenshot(driver);
                    if (screenshot.length > 0) {
                        Allure.addAttachment("Page screenshot on failure", "image/png", new ByteArrayInputStream(screenshot), "png");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[ПОМИЛКА ЛІСТЕНЕРА] Не вдалося обробити падіння: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private byte[] takeScreenshot(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            System.err.println("Не вдалося зробити скріншот через WebDriver: " + e.getMessage());
            return new byte[0];
        }
    }

    private void clearScreenshotsFolder() {
        try {
            File folder = new File("target/screenshots/");
            if (folder.exists() && folder.isDirectory()) {
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        file.delete();
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Не вдалося очистити папку зі скріншотами: " + e.getMessage());
        }
    }
}