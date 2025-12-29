package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage {
	
	public Homepage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath="//a[normalize-space()='Register']")
WebElement registerbtn;

@FindBy(xpath="//input[@name='username']") 
WebElement loginusername;

@FindBy(xpath="//input[@name='password']") 
WebElement loginpassword;

@FindBy(xpath="//input[@value='Log In']") 
WebElement btnlogin;

public void clickRegister()
{
	registerbtn.click();
}

public void setUsername(String uname)
{
	loginusername.sendKeys(uname);
	}

public void setPassword(String pwd)
{
	loginpassword.sendKeys(pwd);;
}
public void clicklogin()
{
	btnlogin.click();
}


}
