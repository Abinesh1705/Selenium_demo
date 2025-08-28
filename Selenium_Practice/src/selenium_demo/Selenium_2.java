//Navigate Back Forward Refresh
//Capture current window size
package selenium_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wd2 = new ChromeDriver();
		wd2.get("https://www.changepond.com/");
//		wd2.get("https://mail.google.com/");   STEP 1
		
		wd2.navigate().to("https://mail.google.com/"); // STEP 2
		Thread.sleep(5000);
		
		wd2.navigate().back();  // backward to webpage
		Thread.sleep(5000);
		wd2.navigate().forward();  // forward to webpage
		Thread.sleep(5000);
		wd2.navigate().refresh();  // refresh of webpage
		
		System.out.println(wd2.manage().window().getSize());
		
		wd2.manage().window().maximize();
		
		System.out.println(wd2.manage().window().getSize());  // get display current window size
		

	}

}
