package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngDemo {

	
	
	//@Beforesuite
	//@Beforetest
	//@Beforeclass
	//@Beforemethod
	//@test
	//@Aftermethod
	//@Afterclass
	//@Aftertest
	//@aftersuite
	
	
	@BeforeTest(alwaysRun = true)
	public void setUp()
	{
		System.out.println("open browser ");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void mthd()
	{
		System.out.println("url loading");
	}
	
	@Test(priority=2,groups = {"smoke","sanity"})
	public void test1()
	{
		System.out.println("test1");
	}
	
	@Test(priority = 3,groups = {"sanity"})
	public void test2()
	{
		System.out.println("test2");
	}
	
	@Test(groups = {"smoke"})
	public void test3()
	{
		System.out.println("test3");
	}
	
	@Test(groups = {"regression"})
	public void test4()
	{
		System.out.println("test4");
	}
	
	@Test(groups = {"regression"})
	public void test5()
	{
		System.out.println("test5");
	}
	
	@Test(groups = {"regression","sanity"})
	public void test6()
	{
		System.out.println("test6");
	}
	
	@Test(groups = {"regression"})
	public void test7()
	{
		System.out.println("test7");
	}
	
	@AfterMethod
	public void aftrmthd()
	{
		System.out.println("report");
	}
	@AfterTest
	public void tearDown()
	{
		System.out.println("browser close");
	}
	
	
	
	
	
	
}
