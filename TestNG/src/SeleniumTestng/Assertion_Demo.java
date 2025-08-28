package SeleniumTestng;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion_Demo {
  @Test
  public void f() {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://www.changepond.com/");
	  
	  String expTitle = driver.getTitle();
	  System.out.println(expTitle);
	  String actTitle = "Leading Digital Transformation with Slable Solutions: Changepond";
	  
	  
	  //SOFT ASSERT
	  SoftAssert softAssert = new SoftAssert();
	  softAssert.assertEquals(expTitle, actTitle);
	  System.out.println("Test Complete");
	  softAssert.assertAll();
	  
	  //HARD ASSERT
	  assertEquals(expTitle, actTitle);
	  System.out.println("Test Complete");
  }
}
