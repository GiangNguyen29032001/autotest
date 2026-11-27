
package tests;

import actions.CheckoutActions;
import data.CheckoutData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutInformationPage;
import untils.Hook;

public class CheckoutInformationTest extends Hook {

 @BeforeMethod(alwaysRun = true)
 public void prepare() {

  // Chuẩn bị dữ liệu và mở trang Checkout Information
  CheckoutActions.openInformation(
          driver,
          "sauce-labs-backpack"
  );
 }

 @Test(
         dataProvider = "information",
         dataProviderClass = CheckoutData.class,
         groups = {"regression", "checkout"}
 )
 public void informationValidation(
         String first,
         String last,
         String zip,
         boolean success,
         String error) {

  // Khởi tạo Page Object
  CheckoutInformationPage checkoutInformationPage =
          new CheckoutInformationPage(driver);

  // Nhập thông tin khách hàng
  checkoutInformationPage.fill(
          first,
          last,
          zip
  );

  // Nhấn Continue
  checkoutInformationPage.proceed();

  // Kiểm tra kết quả
  if (success) {

   // Dữ liệu hợp lệ: chuyển đến Checkout Overview
   Assert.assertTrue(
           driver.getCurrentUrl()
                   .contains("checkout-step-two.html"),
           "Failed to navigate to Checkout Overview!"
   );

  } else {

   // Dữ liệu không hợp lệ: phải ở lại trang Information
   Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"),
           "Invalid checkout data unexpectedly navigated away!");
   // Dữ liệu không hợp lệ: hiển thị thông báo lỗi
   Assert.assertTrue(
           checkoutInformationPage.error().contains(error),
           "Incorrect checkout validation error!"
   );
  }
 }

 @Test(groups = {"regression", "checkout"})
 public void cancelInformation() {

  // Khởi tạo Page Object
  CheckoutInformationPage checkoutInformationPage =
          new CheckoutInformationPage(driver);

  // Nhấn Cancel
  checkoutInformationPage.cancel();

  // Kiểm tra điều hướng về trang Cart
  Assert.assertTrue(
          driver.getCurrentUrl().contains("cart.html"),
          "Failed to navigate back to Cart page!"
  );
 }
}
