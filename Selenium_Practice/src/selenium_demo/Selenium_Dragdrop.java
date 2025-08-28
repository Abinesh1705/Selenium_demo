package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selenium_Dragdrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		driver.manage().window().maximize();
		
		Actions action = new Actions(driver);
		
		WebElement drag1 = driver.findElement(By.id("angular"));
		WebElement drag2 = driver.findElement(By.id("mongo"));
		WebElement drag3 = driver.findElement(By.id("node"));
		WebElement drop = driver.findElement(By.id("droparea"));
		
		action.dragAndDrop(drag1, drop).build().perform();
		Thread.sleep(2000);
		action.dragAndDrop(drag2, drop).build().perform();
		Thread.sleep(2000);
		action.dragAndDrop(drag3, drop).build().perform();
		

	}

}
