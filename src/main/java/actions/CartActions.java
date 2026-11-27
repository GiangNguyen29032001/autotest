
package actions;

import org.openqa.selenium.WebDriver;
import pages.InventoryPage;

public class CartActions {

 // Thêm một hoặc nhiều sản phẩm vào giỏ hàng
 // Sau đó mở trang Your Cart
 public static void addAndOpenCart(
         WebDriver driver,
         String... productIds) {

  // Khởi tạo InventoryPage
  InventoryPage inventoryPage = new InventoryPage(driver);

  // Duyệt danh sách sản phẩm và thêm vào Cart
  for (String productId : productIds) {
   inventoryPage.add(productId);
  }

  // Mở trang Your Cart
  inventoryPage.openCart();
 }
}

