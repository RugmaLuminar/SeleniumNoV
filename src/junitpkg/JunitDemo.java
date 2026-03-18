package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	
	 ChromeDriver driver;
	
	  @Before
	  public void setUp()
	  {
		   driver=new ChromeDriver(); 
		   driver.get("https://www.facebook.com");
	  }
	    
	@Test
	public void titleVerification()
	{	
		String title=driver.getTitle();
		if(title.equals("Facebook"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}	
	}
	
	@Test
	public void contentVerification()
	{
		
		String src=driver.getPageSource();
		if(src.contains("Create a Page"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	
	@After
	public void tearDown()
	{
		driver.quit();
	}
	
	
	

}
