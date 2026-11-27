
package tests;

import actions.CheckoutActions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutCompletePage;
import pages.CheckoutOverviewPage;
import pages.InventoryPage;
import untils.Hook;

public class CheckoutCompleteTest extends Hook {

 CheckoutCompletePage checkoutCompletePage;

 @BeforeMethod(alwaysRun = true)
 public void prepare() {

  // Chuẩn bị dữ liệu và chuyển đến Checkout Overview
  CheckoutActions.openOverview(
          driver,
          "sauce-labs-backpack"
  );

  // Hoàn tất đặt hàng
  CheckoutOverviewPage checkoutOverviewPage =
          new CheckoutOverviewPage(driver);

  checkoutOverviewPage.finish();

  // Khởi tạo trang Checkout Complete
  checkoutCompletePage = new CheckoutCompletePage(driver);
 }

 @Test(groups = {"smoke", "checkout"})
 public void completionHeader() {

  // Kiểm tra thông báo đặt hàng thành công
  Assert.assertEquals(
          checkoutCompletePage.header(),
          "Thank you for your order!",
          "Checkout completion header is incorrect!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void completionMessage() {

  // Kiểm tra nội dung thông báo hoàn tất đơn hàng
  Assert.assertFalse(
          checkoutCompletePage.message().isBlank(),
          "Checkout completion message is empty!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void backHomeButtonVisible() {

  // Kiểm tra nút Back Home có hiển thị không
  Assert.assertTrue(
          checkoutCompletePage.backHomeVisible(),
          "Back Home button is not displayed!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void backHomeNavigation() {

  // Nhấn Back Home
  checkoutCompletePage.backHome();

  // Kiểm tra điều hướng về trang Inventory
  Assert.assertTrue(
          driver.getCurrentUrl().contains("inventory.html"),
          "Failed to navigate back to Inventory page!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void cartEmptyAfterCheckout() {

  // Kiểm tra giỏ hàng đã được làm trống sau Checkout
  InventoryPage inventoryPage = new InventoryPage(driver);

  Assert.assertEquals(
          inventoryPage.badge(),
          0,
          "Cart is not empty after checkout!"
  );
 }
}

