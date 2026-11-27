
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public InventoryPage(WebDriver driver) {
  super(driver);
 }

 // Đếm số lượng sản phẩm trên trang Inventory
 public int productCount() {
  return driver.findElements(
          By.className("inventory_item")
  ).size();
 }

 // Lấy danh sách tên sản phẩm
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

 // Sắp xếp danh sách sản phẩm
 public void sort(String value) {
  new Select(
          el("product-sort-container")
  ).selectByValue(value);
 }

 // Thêm sản phẩm vào giỏ hàng
 public void add(String id) {
  click("add-to-cart-" + id);
  el("remove-" + id);
 }

 // Xóa sản phẩm khỏi giỏ hàng
 public void remove(String id) {
  click("remove-" + id);
  el("add-to-cart-" + id);
 }

 // Lấy nội dung nút Add to cart hoặc Remove
 public String buttonLabel(String id) {

  String addButtonId = "add-to-cart-" + id;

  boolean addButtonExists = !driver.findElements(
          By.cssSelector(
                  "[data-test='" + addButtonId + "']"
          )
  ).isEmpty();

  if (addButtonExists) {
   return text(addButtonId);
  }

  return text("remove-" + id);
 }

 // Lấy số lượng sản phẩm hiển thị trên Cart badge
 public int badge() {

  List<WebElement> badges = driver.findElements(
          By.className("shopping_cart_badge")
  );

  if (badges.isEmpty()) {
   return 0;
  }

  return Integer.parseInt(
          badges.get(0).getText()
  );
 }

 // Mở trang Your Cart
 public void openCart() {
  click(By.className("shopping_cart_link"));
  waitForUrl("cart.html");
  el("checkout");
 }

 // Mở trang chi tiết sản phẩm theo tên
 public void openDetail(String name) {

  driver.findElements(
                  By.className("inventory_item_name")
          )
          .stream()
          .filter(element -> element.getText().equals(name))
          .findFirst()
          .orElseThrow()
          .click();
  waitForUrl("inventory-item.html");
 }

 // Kiểm tra có đang ở trang Inventory không
 public boolean isOnInventory() {
  return driver.getCurrentUrl()
          .contains("inventory.html");
 }
}

