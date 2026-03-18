package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Fbbaseclass;
import pagepkg.CreateAccountPage;

public class CreateAccountTest extends Fbbaseclass{

	
	
	@Test
	public void accountClicktest()
	{
		CreateAccountPage acc=new CreateAccountPage(driver);
		acc.accountclick();
		acc.setValues("abc");
		String title=acc.fbTitle();
		Assert.assertEquals(title, "Facebook");
	}
}
