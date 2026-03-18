package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	 ChromeDriver driver;
		
	  @Before
	  public void setUp()
	  {
		   driver=new ChromeDriver(); 
		   driver.get("https://www.facebook.com");
	  }
	    
	@Test
	public void fbLinkCount()
	{	
		
	List<WebElement> linklist	=driver.findElements(By.tagName("a"));		
		
	System.out.println("total no of links="+linklist.size());
	
	for(WebElement ele:linklist)
	{
		String link=ele.getAttribute("href");
		 String text=ele.getText();
		 //System.out.println("link="+link +"--------------"+text);
		 verifyLink(link);
		 
		 
	}
	}

	private void verifyLink(String link) {
	  
		try
		{
			URI ob=new URI(link);
			 HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			 if(con.getResponseCode()==200)
			 {
				 System.out.println("Successfull -response is 200---"+link);
			 }
			 else if(con.getResponseCode()==404)
			 {
				 System.out.println("Broken Link --response code is 404--"+link);
			 }
		}
		catch (Exception e) {
		System.out.println(e.getMessage());
		}
		
		
	}

}
