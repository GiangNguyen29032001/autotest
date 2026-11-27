
package pages;

import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public CheckoutInformationPage(WebDriver driver) {
  super(driver);
 }

 // Nhập thông tin khách hàng
 public void fill(String firstName, String lastName, String postalCode) {

  // Nhập First Name
  type("firstName", firstName);

  // Nhập Last Name
  type("lastName", lastName);

  // Nhập Zip/Postal Code
  type("postalCode", postalCode);
 }

 // Nhấn Continue để chuyển sang Checkout Overview
 public void proceed() {
  click("continue");
  // Chờ một trong hai kết quả thực tế, không giả định dữ liệu hợp lệ.
  wait.until(org.openqa.selenium.support.ui.ExpectedConditions.or(
          org.openqa.selenium.support.ui.ExpectedConditions.urlContains("checkout-step-two.html"),
          org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(locator("error"))));
 }

 // Nhấn Cancel để quay về Cart
 public void cancel() {
  click("cancel");
  waitForUrl("cart.html");
 }

 // Lấy thông báo lỗi khi nhập dữ liệu không hợp lệ
 public String error() {
  return text("error");
 }
}

