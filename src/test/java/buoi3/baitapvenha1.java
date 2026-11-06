
package buoi3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.HashMap;
import java.util.Map;

public class baitapvenha1 {

    public static void main(String[] args) throws InterruptedException {

        // 1. Cau hinh Chrome
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        // 2. Khoi tao WebDriver
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        String url = "https://saucelabs.com/request-demo";

        try {

            // =========================================
            // TC01 - HAPPY CASE
            // Nhap day du thong tin hop le
            // =========================================

            driver.get(url);
            Thread.sleep(5000);

            WebElement email1 = driver.findElement(
                    By.id("Business-Email"));
            email1.sendKeys("tester@example.com");

            WebElement company1 = driver.findElement(
                    By.id("Company"));
            company1.sendKeys("Test Company");

            WebElement useCase1 = driver.findElement(
                    By.id("Use-Case"));

            Select select1 = new Select(useCase1);
            select1.selectByVisibleText("AI Test Authoring");

            WebElement comments1 = driver.findElement(
                    By.id("Comments"));
            comments1.sendKeys("I want to learn about Sauce Labs.");

            // Kiem tra du lieu da nhap
            if (!email1.getAttribute("value").isEmpty()
                    && !company1.getAttribute("value").isEmpty()
                    && !useCase1.getAttribute("value").isEmpty()) {

                System.out.println(
                        "TC01 - PASS: Da nhap du thong tin hop le");

            } else {
                System.out.println("TC01 - FAIL");
            }

            // Khong submit vi day la website that
            // driver.findElement(
            //     By.cssSelector("button[type='submit'].form-button")
            // ).click();

            Thread.sleep(2000);

            // =========================================
            // TC02 - UNHAPPY CASE
            // Bo trong Company
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement email2 = driver.findElement(
                    By.id("Business-Email"));
            email2.sendKeys("tester@example.com");

            WebElement company2 = driver.findElement(
                    By.id("Company"));

            WebElement useCase2 = driver.findElement(
                    By.id("Use-Case"));

            Select select2 = new Select(useCase2);
            select2.selectByVisibleText("AI Test Authoring");

            driver.findElement(
                    By.cssSelector("button[type='submit'].form-button")
            ).click();

            Thread.sleep(1000);

            String companyError =
                    company2.getAttribute("validationMessage");

            if (companyError != null && !companyError.isEmpty()) {
                System.out.println(
                        "TC02 - PASS: Company required");
                System.out.println("Error: " + companyError);
            } else {
                System.out.println("TC02 - FAIL");
            }

            // =========================================
            // TC03 - UNHAPPY CASE
            // Bo trong Business Email
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement email3 = driver.findElement(
                    By.id("Business-Email"));

            driver.findElement(By.id("Company"))
                    .sendKeys("Test Company");

            WebElement useCase3 = driver.findElement(
                    By.id("Use-Case"));

            Select select3 = new Select(useCase3);
            select3.selectByVisibleText("AI Test Authoring");

            driver.findElement(
                    By.cssSelector("button[type='submit'].form-button")
            ).click();

            Thread.sleep(1000);

            String emailError3 =
                    email3.getAttribute("validationMessage");

            if (emailError3 != null && !emailError3.isEmpty()) {
                System.out.println(
                        "TC03 - PASS: Business Email required");
                System.out.println("Error: " + emailError3);
            } else {
                System.out.println("TC03 - FAIL");
            }

            // =========================================
            // TC04 - UNHAPPY CASE
            // Email sai dinh dang
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement email4 = driver.findElement(
                    By.id("Business-Email"));
            email4.sendKeys("abc");

            driver.findElement(By.id("Company"))
                    .sendKeys("Test Company");

            WebElement useCase4 = driver.findElement(
                    By.id("Use-Case"));

            Select select4 = new Select(useCase4);
            select4.selectByVisibleText("AI Test Authoring");

            driver.findElement(
                    By.cssSelector("button[type='submit'].form-button")
            ).click();

            Thread.sleep(1000);

            String emailError4 =
                    email4.getAttribute("validationMessage");

            if (emailError4 != null && !emailError4.isEmpty()) {
                System.out.println(
                        "TC04 - PASS: Email sai dinh dang");
                System.out.println("Error: " + emailError4);
            } else {
                System.out.println("TC04 - FAIL");
            }

            // =========================================
            // TC05 - UNHAPPY CASE
            // Bo trong tat ca truong required
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement email5 = driver.findElement(
                    By.id("Business-Email"));

            WebElement company5 = driver.findElement(
                    By.id("Company"));

            driver.findElement(
                    By.cssSelector("button[type='submit'].form-button")
            ).click();

            Thread.sleep(1000);

            String error5 =
                    email5.getAttribute("validationMessage");

            if (error5 != null && !error5.isEmpty()
                    && company5.getAttribute("value").isEmpty()) {

                System.out.println(
                        "TC05 - PASS: Required fields empty");
            } else {
                System.out.println("TC05 - FAIL");
            }

            // =========================================
            // TC06 - UNHAPPY CASE
            // Khong chon Use Case
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            driver.findElement(By.id("Business-Email"))
                    .sendKeys("tester@example.com");

            driver.findElement(By.id("Company"))
                    .sendKeys("Test Company");

            WebElement useCase6 = driver.findElement(
                    By.id("Use-Case"));

            Select select6 = new Select(useCase6);

            // Chon option dau tien
            select6.selectByIndex(0);

            String useCaseValue =
                    useCase6.getAttribute("value");

            String useCaseError =
                    useCase6.getAttribute("validationMessage");

            if (useCaseValue != null && useCaseValue.isEmpty()
                    && useCaseError != null
                    && !useCaseError.isEmpty()) {

                System.out.println(
                        "TC06 - PASS: Use Case required");

            } else {
                System.out.println(
                        "TC06 - FAIL: Kiem tra option dropdown");
            }

            // =========================================
            // TC07 - UNHAPPY CASE
            // Email thieu ten mien
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement email7 = driver.findElement(
                    By.id("Business-Email"));
            email7.sendKeys("abc@");

            driver.findElement(By.id("Company"))
                    .sendKeys("Test Company");

            WebElement useCase7 = driver.findElement(
                    By.id("Use-Case"));

            Select select7 = new Select(useCase7);
            select7.selectByVisibleText("AI Test Authoring");

            driver.findElement(
                    By.cssSelector("button[type='submit'].form-button")
            ).click();

            Thread.sleep(1000);

            String emailError7 =
                    email7.getAttribute("validationMessage");

            if (emailError7 != null && !emailError7.isEmpty()) {
                System.out.println(
                        "TC07 - PASS: Email thieu domain");
                System.out.println("Error: " + emailError7);
            } else {
                System.out.println("TC07 - FAIL");
            }

            // =========================================
            // TC08 - BOUNDARY VALUE
            // Company vuot 256 ky tu
            // =========================================

            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement company8 = driver.findElement(
                    By.id("Company"));

            String longCompany = "A".repeat(300);
            company8.sendKeys(longCompany);

            String actualValue =
                    company8.getAttribute("value");

            int actualLength = actualValue.length();

            System.out.println(
                    "TC08 - Company length: " + actualLength);

            if (actualLength == 256) {
                System.out.println(
                        "TC08 - PASS: Gioi han 256 ky tu");
            } else {
                System.out.println(
                        "TC08 - FAIL: Actual length = "
                                + actualLength);
            }

            // =========================================
            // KET THUC
            // =========================================

            System.out.println();
            System.out.println("=== DA CHAY XONG 8 TEST CASE ===");

            Thread.sleep(3000);

        } finally {
            // Dong trinh duyet
            driver.quit();
        }
    }
}
