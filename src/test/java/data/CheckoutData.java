
package data;

import org.testng.annotations.DataProvider;

public class CheckoutData {

 @DataProvider(name = "information")
 public static Object[][] information() {

  return new Object[][] {

          // TC01: Nhập đầy đủ thông tin hợp lệ
          {"Nguyen Thi", "Giang", "100000", true, ""},

          // TC02: Bỏ trống First Name
          {"", "Giang", "100000", false,
                  "First Name is required"},

          // TC03: Bỏ trống Last Name
          {"Nguyen Thi", "", "100000", false,
                  "Last Name is required"},

          // TC04: Bỏ trống Postal Code
          {"Nguyen Thi", "Giang", "", false,
                  "Postal Code is required"},

          // TC05: Bỏ trống tất cả các trường
          {"", "", "", false,
                  "First Name is required"}
  };
 }
}

