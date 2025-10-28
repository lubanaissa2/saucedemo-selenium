package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class ProductPage {
    private WebDriver driver;
    private By firstProductAddButton = By.cssSelector(".inventory_item:first-child button");
    private By shoppingCartLink = By.className("shopping_cart_link");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Add first product to cart
    public void addFirstProductToCart() {
        driver.findElement(firstProductAddButton).click();
    }

    // Go to cart page
    public void goToCart() {
        driver.findElement(shoppingCartLink).click();
    }
}
