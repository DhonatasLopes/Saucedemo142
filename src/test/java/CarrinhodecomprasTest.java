import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.util.HashMap;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CarrinhodecomprasTest {
  private WebDriver driver;
  JavascriptExecutor js;
  private WebDriverWait wait;

  @BeforeEach
  public void setUp() {
    driver = new FirefoxDriver();
    js = (JavascriptExecutor) driver;
    new HashMap<String, Object>();
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  @AfterEach
  public void tearDown() {
    driver.quit();
  }

  @Test
  public void carrinhodecompras() {
    driver.get("https://www.saucedemo.com/");
    driver.manage().window().setSize(new Dimension(1242, 672));

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("*[data-test='username']")));
    driver.findElement(By.cssSelector("*[data-test='username']")).sendKeys("standard_user");
    driver.findElement(By.cssSelector("*[data-test='password']")).sendKeys("secret_sauce");
    driver.findElement(By.cssSelector("*[data-test='login-button']")).click();

    wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("*[data-test='add-to-cart-sauce-labs-backpack']")));
    driver.findElement(By.cssSelector("*[data-test='add-to-cart-sauce-labs-backpack']")).click();

    wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("*[data-test='shopping-cart-link']")));
    driver.findElement(By.cssSelector("*[data-test='shopping-cart-link']")).click();

    
    assertEquals("Swag Labs", driver.findElement(By.cssSelector(".app_logo")).getText());
    assertEquals("Sauce Labs Backpack", driver.findElement(By.cssSelector("*[data-test='inventory-item-name']")).getText());
    assertEquals("$29.99", driver.findElement(By.cssSelector("*[data-test='inventory-item-price']")).getText());

   
    driver.findElement(By.cssSelector("*[data-test='checkout']")).click();
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("*[data-test='firstName']")));
    driver.findElement(By.cssSelector("*[data-test='firstName']")).sendKeys("Dhonatas");
    driver.findElement(By.cssSelector("*[data-test='lastName']")).sendKeys("Lopes");
    driver.findElement(By.cssSelector("*[data-test='postalCode']")).sendKeys("73752-655");
    driver.findElement(By.cssSelector("*[data-test='continue']")).click();

    assertEquals("Sauce Labs Backpack", driver.findElement(By.cssSelector("*[data-test='inventory-item-name']")).getText());
    assertEquals("$29.99", driver.findElement(By.cssSelector("*[data-test='inventory-item-price']")).getText());
    assertEquals("Item total: $29.99", driver.findElement(By.cssSelector("*[data-test='subtotal-label']")).getText());
    assertEquals("Tax: $2.40", driver.findElement(By.cssSelector("*[data-test='tax-label']")).getText());
    assertEquals("Total: $32.39", driver.findElement(By.cssSelector("*[data-test='total-label']")).getText());

    driver.findElement(By.cssSelector("*[data-test='finish']")).click();
  }
}