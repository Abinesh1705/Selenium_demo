//Open Browser
//Open Webpage
//Minimize Maximize
//Thread sleep
//Close Browser
//Capture title
//Fetch Url
package selenium_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver(); // Open Chrome Browser
		String url = "https://www.changepond.com/";
		wd.get(url); // to open a webpage
		
		wd.manage().window().maximize(); // maximize the webpage
		
		Thread.sleep(10000);   // wait for 10seconds
		
		wd.manage().window().minimize(); // maximize the webpage
	
		System.out.println(wd.getTitle());
		
		System.out.println(wd.getCurrentUrl());
		
		System.out.println(wd.getPageSource());
		
//		wd.close();   // close the browser

	}

}
