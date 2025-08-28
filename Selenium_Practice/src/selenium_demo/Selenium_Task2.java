package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Task2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebElement uname = driver.findElement(By.name("username"));
		uname.click();
		Thread.sleep(5000);
		WebElement pass = driver.findElement(By.name("password"));
		pass.click();
		
		WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
		button.click();
		Thread.sleep(5000);
		WebElement error = driver.findElement(By.xpath("//span[text()='Required']"));
		System.out.println(error.getText());
		

	}

}
