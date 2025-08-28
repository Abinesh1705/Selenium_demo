package SeleniumTestng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;

public class Cross_Browser {
	@Parameters({"browser","username","Password"})
	@Test

	public void actualTest(String browser,String username, String Password) throws Exception {
		if (browser.equalsIgnoreCase("chrome")){
			WebDriver driver = new ChromeDriver();
			driver.get("https://ess.changepond.com/#/");
			WebElement id = driver.findElement(By.id("empid"));
			id.sendKeys(username);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebElement pass = driver.findElement(By.name("password"));
			pass.sendKeys(Password);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
			btn.click();
			
		}
		else if (browser.equalsIgnoreCase("firefox")){
			WebDriver driver = new FirefoxDriver();
			driver.get("https://ess.changepond.com/#/");
			WebElement id = driver.findElement(By.id("empid"));
			id.sendKeys(username);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebElement pass = driver.findElement(By.name("password"));
			pass.sendKeys(Password);
			WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
			btn.click();
		}
		else if (browser.equalsIgnoreCase("edge")){
			WebDriver driver = new EdgeDriver();
			driver.get("https://ess.changepond.com/#/");
			WebElement id = driver.findElement(By.id("empid"));
			id.sendKeys(username);
			WebElement pass = driver.findElement(By.name("password"));
			pass.sendKeys(Password);
			WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
			btn.click();
		}
		else {
			throw new Exception("No Browser Available");
		}


	}
	@BeforeTest
	public void beforeTest() {

	}

	@AfterTest
	public void afterTest() {
	}

}
