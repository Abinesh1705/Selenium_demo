package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Handling_Elements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://accounts.saucelabs.com/am/XUI/#login/");
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("idToken1")).sendKeys("Abinesh");
		
		driver.findElement(By.id("idToken2")).sendKeys("Abinesh@17");
		
		driver.findElement(By.className("checkmark")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.linkText("I forgot my password")).click();
		Thread.sleep(3000);
		
		driver.navigate().back();
		
		
	}

}
