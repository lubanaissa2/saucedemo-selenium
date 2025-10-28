package com.example.tests;

import com.example.pages.LoginPage;
import com.example.pages.InventoryPage;
import com.example.pages.ProductPage;
import com.example.pages.CartPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.assertj.core.api.Assertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SauceDemoTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private ProductPage productPage;
    private CartPage cartPage;

    @BeforeAll
    public void setupClass() {
        // Setup driver once
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setup() {
        // Start browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    @DisplayName("Successful login redirects to inventory and shows products")
    public void successfulLoginShowsInventory() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertThat(inventoryPage.isLoaded()).isTrue();
        assertThat(inventoryPage.productCount()).isGreaterThan(0);
        assertThat(inventoryPage.getCurrentUrl()).contains("/inventory.html");
    }

    @Test
    @DisplayName("Locked out user shows error message")
    public void lockedOutUserShowsError() {
        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");
        String err = loginPage.getErrorMessage();
        assertThat(err).isNotEmpty();
    }

    @Test
    @DisplayName("Add first product to cart and go to checkout")
    public void addProductAndGoToCheckout() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productPage.addFirstProductToCart();
        productPage.goToCart();
        assertThat(cartPage.hasItems()).isTrue();
        cartPage.checkout();
        assertThat(driver.getCurrentUrl()).contains("/checkout-step-one.html");
    }

    @AfterEach
    public void tearDown() {
        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
}
