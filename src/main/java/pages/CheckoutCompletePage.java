
package pages;

import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

 // Constructor nhận WebDriver từ class Test
 public CheckoutCompletePage(WebDriver driver) {
  super(driver);
 }

 // Lấy tiêu đề thông báo đặt hàng thành công
 public String header() {
  return text("complete-header");
 }

 // Lấy nội dung thông báo hoàn tất đơn hàng
 public String message() {
  return text("complete-text");
 }

 // Kiểm tra nút Back Home có hiển thị không
 public boolean backHomeVisible() {
  return el("back-to-products").isDisplayed();
 }

 // Nhấn Back Home để quay về trang Inventory
 public void backHome() {
  click("back-to-products");
  waitForUrl("inventory.html");
 }
}
