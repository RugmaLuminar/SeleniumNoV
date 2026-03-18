package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class KPLoginValidation {
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	
	@Test
	public void test() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("rugma@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
	//	Thread.sleep(1000);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlToBe("https://keralaproperty.in/member/myhome/"));
		String actualurl=driver.getCurrentUrl();
		String expurl="https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualurl, expurl,"comparison failed");
		
	}

}
