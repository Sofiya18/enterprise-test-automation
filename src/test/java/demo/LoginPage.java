package demo;
import org.openqa.selenium.*;
public class LoginPage {
 private final WebDriver driver;
 public LoginPage(WebDriver driver){this.driver=driver;}
 public void open(){driver.get("https://www.saucedemo.com/");}
 public void login(String user,String password){driver.findElement(By.id("user-name")).sendKeys(user);driver.findElement(By.id("password")).sendKeys(password);driver.findElement(By.id("login-button")).click();}
 public boolean inventory(){return driver.getCurrentUrl().contains("inventory.html");}
 public boolean error(){return !driver.findElements(By.cssSelector("[data-test=error]")).isEmpty();}
}