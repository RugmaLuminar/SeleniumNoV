package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBloginpage {
	
	WebDriver driver;
	@FindBy(name="email")
	WebElement fbemail;
	
	@FindBy(name="pass")
	WebElement fbpass;
	
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div")
	WebElement fbLoginbutton;
	
	
	public FBloginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void setValues(String username,String password)
	{
		fbemail.sendKeys(username);
		fbpass.sendKeys(password);
		
	}
	
	public void loginclick()
	{
		fbLoginbutton.click();
	}
	
	

}
