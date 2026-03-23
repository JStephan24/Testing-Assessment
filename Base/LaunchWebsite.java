package Base;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class LaunchWebsite {
	protected WebDriver dr;
  
  @BeforeMethod
  public void setUp() {
	  dr=new ChromeDriver();
	  dr.get("https://sauce-demo.myshopify.com/account/register");
	  dr.manage().window().maximize();
  }

  @AfterMethod
  public void tearDown() throws InterruptedException {
	  Thread.sleep(3000);
	  dr.quit();
  }

}