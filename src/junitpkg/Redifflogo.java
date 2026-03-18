package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redifflogo {
	 ChromeDriver driver;
		
	  @Before
	  public void setUp()
	  {
		   driver=new ChromeDriver(); 
		   driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  }
	    
	@Test
	public void logo()
	{	
		
boolean logo=driver.findElement(By.xpath("//div[@class='logo']/a/img")).isDisplayed();
if(logo)
{
	System.out.println("logo is present");
}
else
{
	System.out.println("logo is not present");
}
	}

}
