
package actions;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginActions {

 // Thực hiện đăng nhập vào website SauceDemo
 public static void performLogin(
         WebDriver driver,
         String username,
         String password) {

  // Khởi tạo LoginPage
  LoginPage loginPage = new LoginPage(driver);

  // Gọi phương thức đăng nhập từ LoginPage
  loginPage.login(username, password);
 }
}

