
package tests;

import actions.CheckoutActions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutOverviewPage;
import untils.Hook;

public class CheckoutOverviewTest extends Hook {

 CheckoutOverviewPage checkoutOverviewPage;

 @BeforeMethod(alwaysRun = true)
 public void prepare() {

  // Chuẩn bị dữ liệu và mở màn hình Checkout Overview
  CheckoutActions.openOverview(
          driver,
          "sauce-labs-backpack",
          "sauce-labs-bike-light"
  );

  // Khởi tạo Page Object
  checkoutOverviewPage = new CheckoutOverviewPage(driver);
 }

 @Test(groups = {"regression", "checkout"})
 public void overviewProducts() {

  // Kiểm tra số lượng sản phẩm
  Assert.assertEquals(
          checkoutOverviewPage.names().size(),
          2,
          "Incorrect number of products!"
  );

  // Kiểm tra tên sản phẩm
  Assert.assertTrue(
          checkoutOverviewPage.names()
                  .contains("Sauce Labs Backpack"),
          "Sauce Labs Backpack is not displayed!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void overviewQuantities() {

  // Kiểm tra tất cả sản phẩm có số lượng bằng 1
  Assert.assertTrue(
          checkoutOverviewPage.quantities()
                  .stream()
                  .allMatch(quantity -> quantity == 1),
          "Product quantity is incorrect!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void overviewPrices() {

  // Kiểm tra giá của tất cả sản phẩm lớn hơn 0
  Assert.assertTrue(
          checkoutOverviewPage.prices()
                  .stream()
                  .allMatch(price -> price > 0),
          "Invalid product price!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void subtotalMatchesProducts() {

  // Tính tổng tiền sản phẩm
  double expectedSubtotal = 0;

  for (int i = 0;
       i < checkoutOverviewPage.prices().size();
       i++) {

   expectedSubtotal +=
           checkoutOverviewPage.prices().get(i)
                   * checkoutOverviewPage.quantities().get(i);
  }

  // So sánh tổng tiền thực tế với tổng tiền mong đợi
  Assert.assertEquals(
          checkoutOverviewPage.subtotal(),
          expectedSubtotal,
          0.01,
          "Subtotal does not match product prices!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void taxNonNegative() {

  // Kiểm tra thuế không được âm
  Assert.assertTrue(
          checkoutOverviewPage.tax() >= 0,
          "Tax must not be negative!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void totalMatchesSubtotalAndTax() {

  // Tính tổng tiền mong đợi
  double expectedTotal =
          checkoutOverviewPage.subtotal()
                  + checkoutOverviewPage.tax();

  // So sánh với tổng tiền thực tế
  Assert.assertEquals(
          checkoutOverviewPage.total(),
          expectedTotal,
          0.01,
          "Total does not match Subtotal + Tax!"
  );
 }

 @Test(groups = {"regression", "checkout"})
 public void cancelOverview() {

  // Nhấn Cancel
  checkoutOverviewPage.cancel();

  // Kiểm tra điều hướng về Inventory
  Assert.assertTrue(
          driver.getCurrentUrl().contains("inventory.html"),
          "Failed to navigate back to Inventory page!"
  );
 }

 @Test(groups = {"smoke", "checkout"})
 public void finishNavigation() {

  // Nhấn Finish
  checkoutOverviewPage.finish();

  // Kiểm tra điều hướng đến Checkout Complete
  Assert.assertTrue(
          driver.getCurrentUrl().contains("checkout-complete.html"),
          "Failed to navigate to Checkout Complete page!"
  );
 }
}

