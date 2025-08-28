package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Webelement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver we = new ChromeDriver();
		
		we.get("https://demoqa.com/automation-practice-form");
		
		we.manage().window().maximize();
		
		Thread.sleep(2000);
		
//		we.findElement(By.id("firstName")).click();
//		we.findElement(By.id("firstName")).sendKeys("Raju");
//		Thread.sleep(1500);
//		
//		we.findElement(By.id("firstName")).clear();
//		Thread.sleep(1500);
//		we.findElement(By.id("firstName")).sendKeys("Raja P");
//		Thread.sleep(1500);
		
		WebElement element = we.findElement(By.id("firstName"));
		element.click();
		element.sendKeys("Abinesh");
		element.clear();
		element.sendKeys("Abinesh Ashokan");
		
		System.out.println(element.isDisplayed());
		System.out.println(element.isEnabled());
		
		WebElement radiobutton = we.findElement(By.xpath("//input[@value='Male']"));
		System.out.println(radiobutton.isEnabled());
		System.out.println(radiobutton.isSelected());
		System.out.println(radiobutton.getTagName());
		System.out.println(radiobutton.getSize());
		System.out.println(element.getAttribute("value"));
		
		
		

	}

}
