package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class CartPage {
    private WebDriver driver;
    private By cartItems = By.className("cart_item");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Check if cart has items
    public boolean hasItems() {
        return driver.findElements(cartItems).size() > 0;
    }

    // Click checkout button
    public void checkout() {
        driver.findElement(checkoutButton).click();
    }
}
