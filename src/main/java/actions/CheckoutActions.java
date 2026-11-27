
package actions;

import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.CheckoutInformationPage;

public class CheckoutActions {

 // Chuẩn bị và mở màn hình Checkout: Your Information
 public static void openInformation(
         WebDriver driver,
         String... productIds) {

  // Bước 1: Đăng nhập vào SauceDemo
  LoginActions.performLogin(
          driver,
          "standard_user",
          "secret_sauce"
  );

  // Bước 2: Thêm sản phẩm vào giỏ hàng và mở Cart
  CartActions.addAndOpenCart(
          driver,
          productIds
  );

  // Bước 3: Nhấn Checkout
  CartPage cartPage = new CartPage(driver);
  cartPage.checkout();
 }

 // Chuẩn bị và mở màn hình Checkout: Overview
 public static void openOverview(
         WebDriver driver,
         String... productIds) {

  // Bước 1: Mở màn hình Checkout: Your Information
  openInformation(
          driver,
          productIds
  );

  // Bước 2: Khởi tạo Checkout Information Page
  CheckoutInformationPage checkoutInformationPage =
          new CheckoutInformationPage(driver);

  // Bước 3: Nhập thông tin khách hàng
  checkoutInformationPage.fill(
          "Nguyen Thi",
          "Giang",
          "100000"
  );

  // Bước 4: Nhấn Continue để chuyển sang Overview
  checkoutInformationPage.proceed();
 }
}

