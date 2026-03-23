package AddToCartPack;

import java.time.Duration;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommrrceTest {

    @Test
    public void completePurchaseFlow() {

        // 🔹 Disable Chrome popup (IMPORTANT)
        ChromeOptions options = new ChromeOptions();

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(options);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Open Website
        driver.get("https://www.saucedemo.com/");

        // Step 2: Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Wait for inventory page
        wait.until(ExpectedConditions.urlContains("inventory"));

        // Step 3: Add product
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // Step 4: Click cart
        wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))).click();

        // Wait for cart page
        wait.until(ExpectedConditions.urlContains("cart"));

        // Step 5: Verify product
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name")));
        String productName = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(productName, "Sauce Labs Backpack");

        // Step 6: Checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        // Step 7: Fill details
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        driver.findElement(By.id("first-name")).sendKeys("Bhavna");
        driver.findElement(By.id("last-name")).sendKeys("Test");
        driver.findElement(By.id("postal-code")).sendKeys("400054");

        driver.findElement(By.id("continue")).click();

        // Step 8: Finish
        wait.until(ExpectedConditions.elementToBeClickable(By.id("finish"))).click();

        // Step 9: Verify success
        String successMessage = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(successMessage, "Thank you for your order!");

        System.out.println("✅ Order Placed Successfully!");

        driver.quit();
    }
}