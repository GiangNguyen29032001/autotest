
package tests;

import actions.LoginActions;
import data.LoginData;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import untils.Hook;

import java.time.Duration;

public class LoginTest extends Hook {

 @Test(groups = {"smoke", "login"})
 public void validLogin() {

  // Đăng nhập bằng tài khoản hợp lệ
  LoginActions.performLogin(
          driver,
          "standard_user",
          "secret_sauce"
  );

  // Kiểm tra chuyển đến trang Inventory
  Assert.assertTrue(
          driver.getCurrentUrl().contains("inventory.html"),
          "Login failed: Inventory page was not opened!"
  );

  // Kiểm tra danh sách sản phẩm hiển thị
  Assert.assertTrue(
          driver.findElements(By.className("inventory_item"))
                  .size() > 0,
          "No products displayed after login!"
  );
 }

 @Test(
         dataProvider = "invalidLogins",
         dataProviderClass = LoginData.class,
         groups = {"regression", "login"}
 )
 public void invalidLogin(
         String username,
         String password,
         String expectedError) {

  // Khởi tạo Login Page
  LoginPage loginPage = new LoginPage(driver);

  // Đăng nhập bằng dữ liệu không hợp lệ
  loginPage.login(username, password);

  // Lấy thông báo lỗi thực tế
  String actualError = loginPage.error();

  // Kiểm tra thông báo lỗi
  Assert.assertTrue(
          actualError.contains(expectedError),
          "Incorrect login error message! Actual: " + actualError
  );
 }

 @Test(groups = {"regression", "login"})
 public void inventoryRequiresLogin() {

  // Truy cập Inventory khi chưa đăng nhập
  driver.get("https://www.saucedemo.com/inventory.html");

  // Kiểm tra hệ thống chuyển về trang Login
  Assert.assertEquals(
          driver.getCurrentUrl(),
          "https://www.saucedemo.com/",
          "Unauthenticated user was not redirected to Login!"
  );

  // Kiểm tra thông báo lỗi
  LoginPage loginPage = new LoginPage(driver);

  Assert.assertTrue(
          loginPage.error().contains("You can only access"),
          "Access restriction error was not displayed!"
  );
 }

 @Test(groups = {"regression", "login"})
 public void logout() {

  // Đăng nhập thành công
  LoginActions.performLogin(
          driver,
          "standard_user",
          "secret_sauce"
  );

  // Mở menu
  driver.findElement(
          By.id("react-burger-menu-btn")
  ).click();

  // Chờ và nhấn Logout
  WebDriverWait wait = new WebDriverWait(
          driver,
          Duration.ofSeconds(5)
  );

  wait.until(
          ExpectedConditions.elementToBeClickable(
                  By.id("logout_sidebar_link")
          )
  ).click();

  // Chờ điều hướng hoàn tất rồi kiểm tra URL
  wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
  Assert.assertEquals(
          driver.getCurrentUrl(),
          "https://www.saucedemo.com/",
          "Logout failed: User was not redirected to Login!"
  );
 }
}
