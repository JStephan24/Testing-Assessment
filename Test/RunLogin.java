package Test;

import org.testng.annotations.Test;

import Base.LaunchWebsite;
import Pages.Loginpage;

public class RunLogin extends LaunchWebsite {
  @Test
  public void run() throws InterruptedException {
	  Loginpage lpt=new Loginpage(dr);
	  Thread.sleep(3000);
	  lpt.enterFirstname("abcd");
	  lpt.enterLastname("efgh");
	  lpt.enterEmail("abc@gmail");
	  lpt.enterPassword("1234");
	  
  }
}