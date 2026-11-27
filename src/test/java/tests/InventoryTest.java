
package tests;

import actions.LoginActions;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import untils.Hook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class InventoryTest extends Hook {

 InventoryPage inventoryPage;

 @BeforeMethod(alwaysRun = true)
 public void login() {

  // Đăng nhập trước mỗi test case
  LoginActions.performLogin(
          driver,
          "standard_user",
          "secret_sauce"
  );

  // Khởi tạo Inventory Page
  inventoryPage = new InventoryPage(driver);
 }

 @Test(groups = {"smoke", "inventory"})
 public void productsVisible() {

  // Kiểm tra danh sách sản phẩm hiển thị
  Assert.assertTrue(
          inventoryPage.productCount() > 0,
          "No products displayed!"
  );

  // Kiểm tra số lượng tên và giá sản phẩm
  Assert.assertEquals(
          inventoryPage.names().size(),
          inventoryPage.prices().size(),
          "Product names and prices count do not match!"
  );
 }

 @Test(groups = {"smoke", "inventory"})
 public void addProduct() {

  // Thêm sản phẩm vào giỏ hàng
  inventoryPage.add("sauce-labs-backpack");

  // Kiểm tra số lượng sản phẩm trong Cart
  Assert.assertEquals(
          inventoryPage.badge(),
          1,
          "Cart badge should be 1!"
  );

  // Kiểm tra nút chuyển thành Remove
  Assert.assertEquals(
          inventoryPage.buttonLabel("sauce-labs-backpack"),
          "Remove",
          "Button should display Remove!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void addMultipleProducts() {

  inventoryPage.add("sauce-labs-backpack");
  inventoryPage.add("sauce-labs-bike-light");

  Assert.assertEquals(
          inventoryPage.badge(),
          2,
          "Cart badge should be 2!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void removeProduct() {

  inventoryPage.add("sauce-labs-backpack");
  inventoryPage.remove("sauce-labs-backpack");

  Assert.assertEquals(
          inventoryPage.badge(),
          0,
          "Cart should be empty!"
  );

  Assert.assertEquals(
          inventoryPage.buttonLabel("sauce-labs-backpack"),
          "Add to cart",
          "Button should change back to Add to cart!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void removeAllProducts() {

  inventoryPage.add("sauce-labs-backpack");
  inventoryPage.add("sauce-labs-bike-light");

  inventoryPage.remove("sauce-labs-backpack");
  inventoryPage.remove("sauce-labs-bike-light");

  Assert.assertEquals(
          inventoryPage.badge(),
          0,
          "Cart should be empty after removing all products!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void sortNameAscending() {

  // Sort Name A to Z
  inventoryPage.sort("az");

  List<String> actualNames = inventoryPage.names();
  List<String> expectedNames = new ArrayList<>(actualNames);

  expectedNames.sort(String::compareTo);

  Assert.assertEquals(
          actualNames,
          expectedNames,
          "Products are not sorted A to Z!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void sortNameDescending() {

  // Sort Name Z to A
  inventoryPage.sort("za");

  List<String> actualNames = inventoryPage.names();
  List<String> expectedNames = new ArrayList<>(actualNames);

  expectedNames.sort(Comparator.reverseOrder());

  Assert.assertEquals(
          actualNames,
          expectedNames,
          "Products are not sorted Z to A!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void sortPriceAscending() {

  // Sort Price Low to High
  inventoryPage.sort("lohi");

  List<Double> actualPrices = inventoryPage.prices();
  List<Double> expectedPrices = new ArrayList<>(actualPrices);

  Collections.sort(expectedPrices);

  Assert.assertEquals(
          actualPrices,
          expectedPrices,
          "Products are not sorted by ascending price!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void sortPriceDescending() {

  // Sort Price High to Low
  inventoryPage.sort("hilo");

  List<Double> actualPrices = inventoryPage.prices();
  List<Double> expectedPrices = new ArrayList<>(actualPrices);

  expectedPrices.sort(Comparator.reverseOrder());

  Assert.assertEquals(
          actualPrices,
          expectedPrices,
          "Products are not sorted by descending price!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void cartBadgeAfterRemovingOne() {

  inventoryPage.add("sauce-labs-backpack");
  inventoryPage.add("sauce-labs-bike-light");

  inventoryPage.remove("sauce-labs-bike-light");

  Assert.assertEquals(
          inventoryPage.badge(),
          1,
          "Cart badge should be 1!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void openProductDetail() {

  inventoryPage.openDetail("Sauce Labs Backpack");

  Assert.assertTrue(
          driver.getCurrentUrl().contains("inventory-item.html"),
          "Product detail page was not opened!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void addFromProductDetail() {

  inventoryPage.openDetail("Sauce Labs Backpack");

  // Add product from detail page
  driver.findElement(By.id("add-to-cart")).click();

  Assert.assertEquals(
          inventoryPage.badge(),
          1,
          "Product was not added from detail page!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void removeFromProductDetail() {

  inventoryPage.openDetail("Sauce Labs Backpack");

  // Add product
  driver.findElement(By.id("add-to-cart")).click();

  // Remove product
  driver.findElement(By.id("remove")).click();

  Assert.assertEquals(
          inventoryPage.badge(),
          0,
          "Product was not removed from detail page!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void allPricesPositive() {

  // Kiểm tra tất cả giá sản phẩm lớn hơn 0
  Assert.assertTrue(
          inventoryPage.prices()
                  .stream()
                  .allMatch(price -> price > 0),
          "Some product prices are invalid!"
  );
 }

 @Test(groups = {"regression", "inventory"})
 public void cartNavigation() {

  inventoryPage.openCart();

  Assert.assertTrue(
          driver.getCurrentUrl().contains("cart.html"),
          "Failed to navigate to Cart page!"
  );
 }
}

