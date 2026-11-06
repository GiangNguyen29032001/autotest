
package buoi2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class baivebuoi2_bai2 {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        try {
            // 1. Mo website
            driver.get("https://saucelabs.com/request-demo");

            // 2. Cho form hien thi
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("Business-Email")
                    )
            );

            System.out.println("=== REQUEST DEMO LOCATORS ===");

            // 3. Kiem tra cac Locator
            check(driver, 1, "Request a demo",
                    ".v2-rd-form-heading");

            check(driver, 2, "Business Email",
                    "#Business-Email");

            check(driver, 3, "Company",
                    "#Company");

            check(driver, 4, "Use Case",
                    "#Use-Case");

            check(driver, 5, "Comments",
                    "#Comments");

            check(driver, 6, "Request a Demo Button",
                    "button[type='submit'].form-button");

            check(driver, 7, "Form Note",
                    ".v2-rd-form-note");

            System.out.println("=== HOAN THANH ===");

            Thread.sleep(10000);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            driver.quit();
        }
    }

    public static void check(
            WebDriver driver,
            int stt,
            String name,
            String locator) {

        int count = driver.findElements(
                By.cssSelector(locator)
        ).size();

        System.out.println(
                stt + ". " + name
                        + " | Locator: " + locator
                        + " | Count: " + count
                        + " | " + (count > 0 ? "PASS" : "FAIL")
        );
    }
}
