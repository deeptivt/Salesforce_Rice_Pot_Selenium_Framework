package com.salesforce.pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;
import io.qameta.allure.Step;


public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(15));
        PageFactory.initElements(this.driver, this);
    }


    @Step("Entering username: {username}")
    public void enterUsername(String username) {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameInput)).sendKeys(username);

        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout waiting for username input field.", e);
        }
    }

    @Step("Entering password: {password}")
    public void enterPassword(String password) {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);

        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout waiting for password input field.", e);
        }
    }

    @Step("Clicking login button")
    public void clickLogin() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout waiting for login button to be clickable.", e);
        }
    }

    @Step("Performing login with username: {username}")
    public void doLogin(String username, String password) {
        enterUsername(username);

        enterPassword(password);
        clickLogin();
    }

    @Step("Getting error message from the login page")
    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();

        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout waiting for error message to be visible.", e);
        }
    }
}
