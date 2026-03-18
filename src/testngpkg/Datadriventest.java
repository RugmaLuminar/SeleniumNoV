package testngpkg;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventest {
	
	
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		
	}
	
	@Test
	public void test() throws Exception
	{
		FileInputStream ob=new FileInputStream("C:\\Users\\Admin\\Desktop\\Book.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(ob);
		XSSFSheet sh=wb.getSheet("Sheet1");
		int r=sh.getLastRowNum();
		for(int i=1;i<=r;i++)
		{
			String un=sh.getRow(i).getCell(0).getStringCellValue();
			String pswd=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("username="+un +"password="+pswd);
			driver.get("https://keralaproperty.in/member/login/");
			driver.findElement(By.id("ulogin")).clear();
			driver.findElement(By.id("ulogin")).sendKeys(un);
			driver.findElement(By.id("upass")).clear();
			driver.findElement(By.id("upass")).sendKeys(pswd);
			driver.findElement(By.id("sub_logbtn")).click();
		}
	}

}
