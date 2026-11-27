
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public CartPage(WebDriver driver) {
  super(driver);
 }

 // Đếm số lượng sản phẩm trong giỏ hàng
 public int count() {
  return driver.findElements(
          By.className("cart_item")
  ).size();
 }

 // Lấy danh sách tên sản phẩm trong giỏ hàng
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

 // Lấy danh sách số lượng của từng sản phẩm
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

 // Kiểm tra button có tồn tại trên trang hay không
 public boolean buttonExists(String id) {
  return !driver.findElements(
          By.cssSelector("[data-test='" + id + "']")
  ).isEmpty();
 }

 // Xóa sản phẩm khỏi giỏ hàng
 public void remove(String id) {
  click("remove-" + id);
  wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(locator("remove-" + id)));
 }

 // Quay lại trang Inventory
 public void continueShopping() {
  click("continue-shopping");
  waitForUrl("inventory.html");
 }

 // Chuyển sang trang Checkout Information
 public void checkout() {
  click("checkout");
  waitForUrl("checkout-step-one.html");
 }
}

