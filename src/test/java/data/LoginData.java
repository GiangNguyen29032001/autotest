
package data;

import org.testng.annotations.DataProvider;

public class LoginData {

 @DataProvider(name = "invalidLogins")
 public static Object[][] invalidLogins() {

  return new Object[][] {

          // TC01: Đăng nhập sai Password
          {
                  "standard_user",
                  "wrong_password",
                  "Username and password do not match"
          },

          // TC02: Đăng nhập sai Username
          {
                  "wrong_user",
                  "secret_sauce",
                  "Username and password do not match"
          },

          // TC03: Sai cả Username và Password
          {
                  "wrong_user",
                  "wrong_password",
                  "Username and password do not match"
          },

          // TC04: Bỏ trống Username
          {
                  "",
                  "secret_sauce",
                  "Username is required"
          },

          // TC05: Bỏ trống Password
          {
                  "standard_user",
                  "",
                  "Password is required"
          },

          // TC06: Bỏ trống cả Username và Password
          {
                  "",
                  "",
                  "Username is required"
          },

          // TC07: Đăng nhập bằng tài khoản bị khóa
          {
                  "locked_out_user",
                  "secret_sauce",
                  "Sorry, this user has been locked out"
          }
  };
 }
}

