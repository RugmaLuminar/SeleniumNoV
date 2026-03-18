package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepkg.Fbbaseclass;
import pagepkg.FBloginpage;

public class Fblogintest extends Fbbaseclass {
	
	
	
	@Test
	public void test()
	{
		FBloginpage ob=new FBloginpage(driver);
		ob.setValues("abc@gmail.com", "abc123");
		ob.loginclick();
	}

}
