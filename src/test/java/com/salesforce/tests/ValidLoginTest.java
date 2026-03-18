package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class ValidLoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeTest
    public void setup() {
        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://login.salesforce.com/?locale=in");
            loginPage = new LoginPage(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize WebDriver for ValidLoginTest.", e);
        }
    }

    @Test
    @Description("Verify valid login scenario")
    @Severity(SeverityLevel.CRITICAL)
    public void testValidLogin() {
        try {
            loginPage.doLogin("valid.username@salesforce.com", "ValidPassword123!");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            boolean isLoggedIn = wait.until(ExpectedConditions.urlContains("home"));
            Assert.assertTrue(isLoggedIn, "User should be redirected to the home page upon successful login.");
        } catch (Exception e) {
            Assert.fail("Valid login process failed due to: " + e.getMessage());
        }
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Failed to tear down WebDriver: " + e.getMessage());
            }
        }
    }
}
