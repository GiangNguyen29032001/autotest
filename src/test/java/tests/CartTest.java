
package tests;

import actions.CartActions;
import actions.LoginActions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import untils.Hook;

public class CartTest extends Hook {

 @BeforeMethod(alwaysRun = true)
 public void login() {
  LoginActions.performLogin(
          driver,
          "standard_user",
          "secret_sauce"
  );
 }

 @Test(groups = {"regression", "cart"})
 public void emptyCart() {
  new InventoryPage(driver).openCart();

  Assert.assertEquals(
          new CartPage(driver).count(),
          0
  );
 }

 @Test(groups = {"regression", "cart"})
 public void cartButtons() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack"
  );

  CartPage cartPage = new CartPage(driver);

  Assert.assertTrue(
          cartPage.buttonExists("continue-shopping")
  );

  Assert.assertTrue(
          cartPage.buttonExists("checkout")
  );

  Assert.assertTrue(
          cartPage.buttonExists("remove-sauce-labs-backpack")
  );
 }

 @Test(groups = {"smoke", "cart"})
 public void productNameAndQuantity() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack"
  );

  CartPage cartPage = new CartPage(driver);

  Assert.assertTrue(
          cartPage.names().contains("Sauce Labs Backpack")
  );

  Assert.assertEquals(
          cartPage.quantities().get(0).intValue(),
          1
  );
 }

 @Test(groups = {"regression", "cart"})
 public void cartPriceMatchesInventory() {
  InventoryPage inventoryPage = new InventoryPage(driver);

  int index = inventoryPage.names()
          .indexOf("Sauce Labs Backpack");

  double expectedPrice = inventoryPage.prices().get(index);

  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack"
  );

  CartPage cartPage = new CartPage(driver);

  double actualPrice = cartPage.prices()
          .get(0)
          .doubleValue();

  Assert.assertEquals(
          actualPrice,
          expectedPrice,
          0.001
  );
 }

 @Test(groups = {"regression", "cart"})
 public void multipleProducts() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack",
          "sauce-labs-bike-light"
  );

  CartPage cartPage = new CartPage(driver);

  Assert.assertEquals(
          cartPage.count(),
          2
  );
 }

 @Test(groups = {"regression", "cart"})
 public void removeInCart() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack"
  );

  CartPage cartPage = new CartPage(driver);

  cartPage.remove("sauce-labs-backpack");

  Assert.assertEquals(
          cartPage.count(),
          0
  );
 }

 @Test(groups = {"regression", "cart"})
 public void continueShopping() {
  new InventoryPage(driver).openCart();

  CartPage cartPage = new CartPage(driver);
  cartPage.continueShopping();

  Assert.assertTrue(
          driver.getCurrentUrl().contains("inventory.html")
  );
 }

 @Test(groups = {"smoke", "cart"})
 public void checkoutNavigation() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack"
  );

  CartPage cartPage = new CartPage(driver);
  cartPage.checkout();

  Assert.assertTrue(
          driver.getCurrentUrl().contains("checkout-step-one.html")
  );
 }

 @Test(groups = {"regression", "cart"})
 public void badgeAfterRemove() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack",
          "sauce-labs-bike-light"
  );

  CartPage cartPage = new CartPage(driver);
  cartPage.remove("sauce-labs-backpack");

  InventoryPage inventoryPage = new InventoryPage(driver);

  Assert.assertEquals(
          inventoryPage.badge(),
          1
  );
 }

 @Test(groups = {"regression", "cart"})
 public void productCountMatchesBadge() {
  CartActions.addAndOpenCart(
          driver,
          "sauce-labs-backpack",
          "sauce-labs-bike-light"
  );

  CartPage cartPage = new CartPage(driver);
  InventoryPage inventoryPage = new InventoryPage(driver);

  Assert.assertEquals(
          cartPage.count(),
          inventoryPage.badge()
  );
 }
}

