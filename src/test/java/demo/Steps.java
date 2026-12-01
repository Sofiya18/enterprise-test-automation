package demo;
import io.cucumber.java.en.*;
import io.cucumber.java.After;
import org.openqa.selenium.chrome.*;
import static org.junit.Assert.*;
public class Steps {
 ChromeDriver driver; LoginPage page;
 @Given("the demo login page") public void open(){driver=new ChromeDriver(new ChromeOptions().addArguments("--headless=new","--no-sandbox","--disable-dev-shm-usage"));page=new LoginPage(driver);page.open();}
 @When("I sign in as {string}") public void login(String user){page.login(user,"secret_sauce");}
 @Then("inventory is visible") public void inventory(){assertTrue(page.inventory());}
 @Then("an error is visible") public void error(){assertTrue(page.error());}
 @After public void close(){if(driver!=null)driver.quit();}
}