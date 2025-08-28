package SeleniumTestng;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProperties {
  @Test
  public void f() throws Exception {
	  FileReader fr = new FileReader("C:\\Users\\abinesh.ashokan\\Documents\\Selenium\\TestNG\\src\\SeleniumTestng\\Data.properties");
	  Properties p = new Properties();
	  
	  p.load(fr);
	  
	  WebDriver driver = new ChromeDriver();
	  
	  driver.get(p.getProperty("url"));
	  
	  WebElement user = driver.findElement((By.id("user-name")));
	  user.sendKeys(p.getProperty("id"));
	  
	  WebElement pass = driver.findElement((By.id("password")));
	  pass.sendKeys(p.getProperty("pass"));
	  
	  Thread.sleep(2000);
	  WebElement btn = driver.findElement(By.id("login-button"));
	  btn.click();
  }
}
