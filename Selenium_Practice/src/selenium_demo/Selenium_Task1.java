package selenium_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_Task1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wd1 = new FirefoxDriver();
		
		wd1.manage().window().maximize();
		
		wd1.get("https://mail.google.com/");
		
		wd1.manage().window().minimize();
		
		String title = wd1.getTitle();
		
		if(title.equals("Welcome")) {
			System.out.println("Passed");
		}
		else {
			System.out.println("Failed");
		}
		System.out.println(wd1.getCurrentUrl());
		
		Thread.sleep(10000);
		
		wd1.close();
		
		

	}

}
