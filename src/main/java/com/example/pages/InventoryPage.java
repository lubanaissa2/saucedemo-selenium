package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class InventoryPage {
    private WebDriver driver;
    private By inventoryContainer = By.id("inventory_container");
    private By products = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Check if inventory page is loaded
    public boolean isLoaded() {
        try {
            return driver.findElement(inventoryContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Get number of products
    public int productCount() {
        try {
            return driver.findElements(products).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
