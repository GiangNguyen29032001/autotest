
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutOverviewPage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public CheckoutOverviewPage(WebDriver driver) {
  super(driver);
 }

 // Lấy danh sách tên sản phẩm trong Checkout Overview
 public List<String> names() {
  return driver.findElements(
                  By.className("inventory_item_name")
          )
          .stream()
          .map(WebElement::getText)
          .toList();
 }

 // Lấy danh sách giá sản phẩm
 public List<Double> prices() {
  return driver.findElements(
                  By.className("inventory_item_price")
          )
          .stream()
          .map(element -> Double.parseDouble(
                  element.getText().replace("$", "")
          ))
          .toList();
 }

 // Lấy danh sách số lượng từng sản phẩm
 public List<Integer> quantities() {
  return driver.findElements(
                  By.className("cart_quantity")
          )
          .stream()
          .map(element -> Integer.parseInt(
                  element.getText()
          ))
          .toList();
 }

 // Chuyển chuỗi tiền tệ thành số Double
 private double amount(String id) {
  return Double.parseDouble(
          text(id).replaceAll("[^0-9.]", "")
  );
 }

 // Lấy tổng tiền sản phẩm trước thuế
 public double subtotal() {
  return amount("subtotal-label");
 }

 // Lấy số tiền thuế
 public double tax() {
  return amount("tax-label");
 }

 // Lấy tổng tiền thanh toán
 public double total() {
  return amount("total-label");
 }

 // Nhấn Finish để hoàn tất đơn hàng
 public void finish() {
  click("finish");
  waitForUrl("checkout-complete.html");
 }

 // Nhấn Cancel để hủy Checkout
 public void cancel() {
  click("cancel");
  waitForUrl("inventory.html");
 }
}
