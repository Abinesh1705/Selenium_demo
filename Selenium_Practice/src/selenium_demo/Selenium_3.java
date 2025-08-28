//Custom Size - Dimension

package selenium_demo;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_3 {

	public static void main(String[] args) {
		
		WebDriver d = new ChromeDriver();
		
		d.get("https://accounts.saucelabs.com/am/XUI/#login/");
		
		Dimension d1 = new Dimension(1000, 700);
		
		d.manage().window().setSize(d1);
		

	}

}
