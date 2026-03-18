package testngpkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Titlecomparison {
	
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	@Test
	public void test()
	{
		String actualTitle=driver.getTitle();
		String expTitle="google";
		Assert.assertEquals(actualTitle, expTitle,"Title comparison failed");
		System.out.println("hello");
	
	}
	
	@Test
	public void contentVerification()
	{
		String src=driver.getPageSource();
		Assert.assertTrue(src.contains("Gmail"),"test failed");
	 	
	}
	

}
