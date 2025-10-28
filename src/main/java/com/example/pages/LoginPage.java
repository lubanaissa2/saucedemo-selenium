package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open login page
    public void open() {
        driver.get("https://www.saucedemo.com/");
    }

    // Perform login
    public void login(String username, String password) {
        WebElement u = driver.findElement(usernameInput);
        u.clear();
        u.sendKeys(username);
        WebElement p = driver.findElement(passwordInput);
        p.clear();
        p.sendKeys(password);
        driver.findElement(loginButton).click();
    }

    // Get error message if login fails
    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
