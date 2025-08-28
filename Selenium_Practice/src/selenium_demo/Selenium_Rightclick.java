package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_Rightclick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/login.php");
		WebElement user = driver.findElement(By.id("email"));
		
		Actions action = new Actions(driver);
		
		action.moveToElement(user).click().build().perform();
		action.moveToElement(user).contextClick().build().perform();
		user.sendKeys("Abinesh");
		action.moveToElement(user).doubleClick().build().perform();
	}

}
