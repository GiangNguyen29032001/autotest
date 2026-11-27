package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
 protected final WebDriver driver;
 protected final WebDriverWait wait;
 public BasePage(WebDriver driver) {
  this.driver = driver;
  this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 }
 protected By locator(String id) {
  return By.cssSelector("[data-test='" + id + "']");
 }
 protected WebElement el(String id) {
  return wait.until(ExpectedConditions.visibilityOfElementLocated(locator(id)));
 }
 // Tìm lại element nếu DOM thay đổi trong lúc click.
 protected void click(String id) {
  click(locator(id));
 }
 protected void click(By by) {
  wait.until(d -> {
   try {
    WebElement element = d.findElement(by);
    if (!element.isDisplayed() || !element.isEnabled()) return false;
    element.click();
    return true;
   } catch (NoSuchElementException | StaleElementReferenceException | ElementNotInteractableException e) {
    return false;
   }
  });
 }
 protected void type(String id, String value) {
  wait.until(d -> {
   try {
    WebElement element = d.findElement(locator(id));
    if (!element.isDisplayed() || !element.isEnabled()) return false;
    element.clear();
    if (!value.isEmpty()) element.sendKeys(value);
    return value.equals(element.getDomProperty("value"));
   } catch (NoSuchElementException | StaleElementReferenceException | ElementNotInteractableException e) {
    return false;
   }
  });
 }
 protected String text(String id) {
  return wait.until(d -> {
   try {
    WebElement element = d.findElement(locator(id));
    return element.isDisplayed() ? element.getText() : null;
   } catch (NoSuchElementException | StaleElementReferenceException e) {
    return null;
   }
  });
 }
 protected void waitForUrl(String fragment) {
  wait.until(ExpectedConditions.urlContains(fragment));
 }
}
