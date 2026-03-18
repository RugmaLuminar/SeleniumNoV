package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class ContentVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		String src=driver.getPageSource();
		String expected="Create a Page";
		if(src.contains(expected))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
		driver.quit();
		

	}

}
