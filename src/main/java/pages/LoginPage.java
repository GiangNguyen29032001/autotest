
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public LoginPage(WebDriver driver) {
  super(driver);
 }

 // Nhập Username
 public void enterUsername(String username) {
  type("username", username);
 }

 // Nhập Password
 public void enterPassword(String password) {
  type("password", password);
 }

 // Nhấn nút Login
 public void clickLogin() {
  click("login-button");
  wait.until(org.openqa.selenium.support.ui.ExpectedConditions.or(
          org.openqa.selenium.support.ui.ExpectedConditions.urlContains("inventory.html"),
          org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(locator("error"))));
 }

 // Thực hiện đăng nhập
 public void login(String username, String password) {

  // Nhập Username
  enterUsername(username);

  // Nhập Password
  enterPassword(password);

  // Click Login
  clickLogin();
 }

 // Lấy nội dung thông báo lỗi đăng nhập
 public String error() {
  return text("error");
 }

 // Kiểm tra thông báo lỗi có tồn tại hay không
 public boolean errorDisplayed() {
  return !driver.findElements(
          By.cssSelector("[data-test='error']")
  ).isEmpty();
 }
}

