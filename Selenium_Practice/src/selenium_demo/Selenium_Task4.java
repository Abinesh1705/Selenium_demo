package selenium_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Task4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String first = driver.getWindowHandle();
		driver.get("https://ess.changepond.com/#/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.TAB);
		String second = driver.getWindowHandle();
		driver.get("https://www.changepond.com/");
		
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.TAB);
		String third = driver.getWindowHandle();
		driver.get("https://www.geeksforgeeks.org/");
		
		Thread.sleep(2000);
		driver.switchTo().window(first);
		Thread.sleep(2000);
		driver.switchTo().window(second);
		Thread.sleep(2000);
		driver.switchTo().window(third);
		Thread.sleep(2000);
		driver.switchTo().window(second);
		Thread.sleep(2000);
		driver.switchTo().window(first);
		Thread.sleep(2000);
		driver.switchTo().window(third);
		
		driver.switchTo().window(third).close();
		Thread.sleep(2000);
		driver.quit();
		
//		driver.close();
		


	}

}
