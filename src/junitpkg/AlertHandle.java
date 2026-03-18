package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandle {
	
	 ChromeDriver driver;
		
	  @Before
	  public void setUp()
	  {
		   driver=new ChromeDriver(); 
		   driver.get("file:///E:/Rugma/selenium%20notes/alert.html");
	  }
	    
	@Test
	public void logo()
	{	
		
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		System.out.println("alerttext="+alerttext);
		a.accept();// to accept alert
		//a.dismiss(); //to cancel alert
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc123");
		
		
		
	}
		
		

}
