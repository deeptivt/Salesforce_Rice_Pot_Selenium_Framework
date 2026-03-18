package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class InvalidLoginTest {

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
            throw new RuntimeException("Failed to initialize WebDriver for InvalidLoginTest.", e);
        }
    }

    @Test
    @Description("Verify valid error message is displayed on invalid login parameters")
    @Severity(SeverityLevel.NORMAL)
    public void testInvalidLogin() {
        try {
            loginPage.doLogin("invalid_username@salesforce.com", "WrongPassword456!");
            String expectedErrorMessage = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Invalid login error message did not match expectations.");
        } catch (Exception e) {
            Assert.fail("Invalid login process failed unexpectedly due to: " + e.getMessage());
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
