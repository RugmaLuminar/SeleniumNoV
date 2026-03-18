package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumFirstScript {

	public static void main(String[] args) {
	
		//chromedriver
		//edgedriver
		//firefoxdriver
		//safaridriver
		
		ChromeDriver driver=new ChromeDriver();//open browser
		driver.get("https://www.facebook.com"); //load
		String actualTitle=driver.getTitle();
		System.out.println("Actual Title="+actualTitle);
		String expTitle="facebook";
		if(actualTitle.equals(expTitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
		driver.quit();//
		
		
		

	}

}
