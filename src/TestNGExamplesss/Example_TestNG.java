package TestNGExamplesss;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Example_TestNG {
	WebDriver driver;
@BeforeClass
public void setup() {
	driver = new FirefoxDriver();
}
@AfterClass
public void teardown() {
	driver.quit();
}
@Test
public void TC001() throws Exception {
	driver.get("https://ctcorphyd.com/SureshIT/login.php");
	Reporter.log("Application opened");
	driver.findElement(By.name("txtUserName")).sendKeys("sureshit");
	driver.findElement(By.name("txtPassword")).sendKeys("sureshit");
	driver.findElement(By.name("Submit")).click();
	Thread.sleep(3000);
	System.out.println("Login completed");
	Reporter.log("Login completed");
	Reporter.log(driver.getTitle());
	driver.findElement(By.linkText("Logout")).click();
	Reporter.log("Logout completed");
}
}