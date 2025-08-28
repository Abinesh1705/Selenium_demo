package selenium_demo;

import java.awt.Window;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_TabHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		String main_window = driver.getWindowHandle();
		driver.get("https://ess.changepond.com/#/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.TAB);
		String next_window = driver.getWindowHandle();
		driver.get("https://www.changepond.com/");
		
		Thread.sleep(2000);
		driver.switchTo().window(main_window);
	}

}
