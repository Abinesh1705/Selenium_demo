package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_ScrollBarHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		d.get("https://demo.automationtesting.in/Register.html");
		d.manage().window().maximize();

		
		WebElement submit = d.findElement(By.id("Button1"));
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor)d;
		js.executeScript("arguments[0].scrollIntoView();",submit);
//		js.executeScript("scroll(0,450)");
//		Thread.sleep(5000);
//		js.executeScript("scroll(0,-150)");

	}

}
