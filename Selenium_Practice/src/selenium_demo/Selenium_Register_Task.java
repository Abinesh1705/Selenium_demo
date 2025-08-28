package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selenium_Register_Task {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Abinesh");
		
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Ashokan");
		
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Thiruverkadu Chennai");
		
		driver.findElement(By.xpath("//input[@ng-model='EmailAdress']")).sendKeys("abinesh170502@gmail.com");
		
		driver.findElement(By.xpath("//input[@ng-model='Phone']")).sendKeys("6382568128");
		
		driver.findElement(By.xpath("//input[@value='Male']")).click();
		
//		driver.findElement(By.xpath("//input[@value='FeMale']")).click();
		
		driver.findElement(By.id("checkbox1")).click();
		
		driver.findElement(By.id("msdd")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Japanese')]")).click();
		
		Thread.sleep(2000);
		Select s = new Select(driver.findElement(By.id("Skills")));
		s.selectByVisibleText("C");
//		s.selectByIndex(6);
		
		driver.findElement(By.xpath("//span[@role='combobox']")).click();
		driver.findElement(By.xpath("//li[contains(text(),'India')]")).click();
		
		Select s1 = new Select(driver.findElement(By.id("yearbox")));
		s1.selectByValue("2002");
		Thread.sleep(2000);
		
		Select s2 = new Select(driver.findElement(By.xpath("//select[@ng-model='monthbox']")));
		s2.selectByVisibleText("May");
		Thread.sleep(2000);
		
		Select s3 = new Select(driver.findElement(By.id("daybox")));
		s3.selectByValue("17");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@ng-model='Password']")).sendKeys("Dreamabi@1717");
		driver.findElement(By.xpath("//input[@ng-model='CPassword']")).sendKeys("Dreamabi@1717");
	
		driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\abinesh.ashokan\\Downloads\\Coding.jpg");
		
		
	}

}
