package SeleniumTestng;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class DemoBlaze_Task {
	@Parameters({"user","pass"})
  @Test
  public void login(String user,String pass) throws IOException {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://demoblaze.com/");
	  
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  WebElement signup = driver.findElement(By.id("signin2"));
	  signup.click();
	  
	  WebElement uname = driver.findElement(By.id("sign-username"));
	  uname.sendKeys(user);
	  
	  WebElement upass = driver.findElement(By.id("sign-password"));
	  upass.sendKeys(pass);
	  
	  WebElement btn = driver.findElement(By.xpath("//button[@onclick='register()']"));
	  btn.click();
 
	  File fr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  Files.copy(fr,new File("C:\\Screenshot\\img.jepg"));
	  
  }
}
