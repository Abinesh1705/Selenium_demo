package SeleniumTestng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTesting {
	@Test(priority = 1)
	public void Loginchrome() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://ess.changepond.com/#/");
		WebElement id = driver.findElement(By.id("empid"));
		id.sendKeys("4720");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("170502");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		btn.click();
	}
	
	@Test(priority = 2)
	public void LoginEdge() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://ess.changepond.com/#/");
		WebElement id = driver.findElement(By.id("empid"));
		id.sendKeys("4720");
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("170502");
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		btn.click();
	}
	
	@Test(priority = 2)
	public void LoginFirefox() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://ess.changepond.com/#/");
		WebElement id = driver.findElement(By.id("empid"));
		id.sendKeys("4720");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys("170502");
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		btn.click();
	}
}
