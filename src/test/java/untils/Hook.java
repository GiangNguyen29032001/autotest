package untils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class Hook {

 protected WebDriver driver;

 @BeforeMethod(alwaysRun = true)
 public void setUp() {

  // Khởi tạo trình duyệt Chrome
  driver = new ChromeDriver();

  // Phóng to cửa sổ trình duyệt
  driver.manage().window().maximize();

  // Dùng Explicit Wait, không trộn với Implicit Wait
  driver.manage().timeouts()
          .implicitlyWait(Duration.ZERO);

  // Mở website SauceDemo
  driver.get("https://www.saucedemo.com/");
 }

 @AfterMethod(alwaysRun = true)
 public void tearDown() {

  // Đóng trình duyệt sau mỗi test case
  if (driver != null) {
   driver.quit();
  }
 }
}

