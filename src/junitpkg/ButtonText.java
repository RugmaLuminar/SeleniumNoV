package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ButtonText {
	
	
	 ChromeDriver driver;
		
	  @Before
	  public void setUp()
	  {
		   driver=new ChromeDriver(); 
		   driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  }
	    
	@Test
	public void dropDownmthd()
	{	
		String buttontext=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).getAttribute("value");
		
		if(buttontext.equals("Check availability"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
	}
	
	
	

}
