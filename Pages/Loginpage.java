package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	protected WebDriver dr;
	
	private By fn=By.name("customer[first_name]");
	private By ln=By.name("customer[last_name]");
	private By em=By.name("customer[email]");
	private By pwd=By.name("customer[password]");
	private By submit=By.xpath("//input[@value='Create']");
	
  
  public Loginpage(WebDriver dr)
  {
	  this.dr=dr;
  }
  public void enterFirstname(String firstname)
	{
		dr.findElement(fn).sendKeys(firstname);
	}
  
  public void enterLastname(String lastname)
	{
		dr.findElement(ln).sendKeys(lastname);
	}
	
	public void enterEmail(String email)
	{
		dr.findElement(em).sendKeys(email);
	}
  
	public void enterPassword(String password)
	{
		dr.findElement(pwd).sendKeys(password);
	}
	public void enterSubmit()
	{
		dr.findElement(submit).click();;
	}
	
}