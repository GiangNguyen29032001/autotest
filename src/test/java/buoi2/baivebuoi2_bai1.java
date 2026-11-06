
package buoi2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class baivebuoi2_bai1 {

    public static void main(String[] args) {

        // Cau hinh Chrome
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        try {
            // 1. Mo website
            driver.get("https://www.saucedemo.com/");

            // 2. Dang nhap
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("user-name")
            )).sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button")).click();

            // 3. Them 3 san pham
            String[] products = {
                    "add-to-cart-sauce-labs-backpack",
                    "add-to-cart-sauce-labs-bike-light",
                    "add-to-cart-sauce-labs-bolt-t-shirt"
            };

            for (String product : products) {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.id(product)
                )).click();
            }

            // 4. Mo gio hang
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.className("shopping_cart_link")
            )).click();

            // 5. Checkout
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("checkout")
            )).click();

            // 6. Nhap thong tin
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("first-name")
            )).sendKeys("Nguyen");

            driver.findElement(By.id("last-name"))
                    .sendKeys("Van A");

            driver.findElement(By.id("postal-code"))
                    .sendKeys("100000");

            driver.findElement(By.id("continue")).click();

            // ====================================
            // CHECKOUT OVERVIEW - 10 LOCATOR
            // ====================================

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("checkout_summary_container")
            ));

            System.out.println("\n=== CHECKOUT OVERVIEW ===");

            checkLocator(driver, 1, "Logo Swag Labs",
                    ".app_logo");

            checkLocator(driver, 2, "Checkout Overview Title",
                    "[data-test='title']");

            checkLocator(driver, 3, "Cart List",
                    "[data-test='cart-list']");

            checkLocator(driver, 4, "QTY",
                    "[data-test='cart-quantity-label']");

            checkLocator(driver, 5, "Description",
                    "[data-test='cart-desc-label']");

            checkLocator(driver, 6, "Product Name",
                    "[data-test='inventory-item-name']");

            checkLocator(driver, 7, "Product Description",
                    "[data-test='inventory-item-desc']");

            checkLocator(driver, 8, "Product Price",
                    "[data-test='inventory-item-price']");

            checkLocator(driver, 9, "Cancel Button",
                    "#cancel");

            checkLocator(driver, 10, "Finish Button",
                    "#finish");

            // Dung 10 giay quan sat
            Thread.sleep(10000);

            // Nhan Finish
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("finish")
            )).click();

            // ====================================
            // CHECKOUT COMPLETE - 9 LOCATOR
            // ====================================

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("checkout_complete_container")
            ));

            System.out.println("\n=== CHECKOUT COMPLETE ===");

            checkLocator(driver, 11, "Logo Swag Labs",
                    ".app_logo");

            checkLocator(driver, 12, "Shopping Cart",
                    "[data-test='shopping-cart-link']");

            checkLocator(driver, 13, "Complete Container",
                    "#checkout_complete_container");

            checkLocator(driver, 14, "Confirmation Image",
                    "[data-test='pony-express']");

            checkLocator(driver, 15, "Thank You Message",
                    "[data-test='complete-header']");

            checkLocator(driver, 16, "Complete Text",
                    "[data-test='complete-text']");

            checkLocator(driver, 17, "Back Home Button",
                    "#back-to-products");

            checkLocator(driver, 18, "Generate PDF Button",
                    "#generate-pdf-order");

            checkLocator(driver, 19, "Footer",
                    "[data-test='footer']");

            // Dung 10 giay quan sat
            Thread.sleep(10000);

            System.out.println("\nHOAN THANH KIEM TRA 19 LOCATOR");

        } catch (Exception e) {
            System.out.println("Loi tai URL: "
                    + driver.getCurrentUrl());
            e.printStackTrace();

        } finally {
            driver.quit();
        }
    }

    // Ham kiem tra Locator
    public static void checkLocator(
            WebDriver driver,
            int stt,
            String name,
            String cssSelector) {

        List<WebElement> elements = driver.findElements(
                By.cssSelector(cssSelector)
        );

        System.out.println(
                stt + ". " + name
                        + " | CSS: " + cssSelector
                        + " | So phan tu: " + elements.size()
                        + " | " + (elements.isEmpty() ? "FAIL" : "PASS")
        );
    }
}
