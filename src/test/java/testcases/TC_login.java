package testcases;

import org.testng.Assert;
//import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

//import pageObjects.Basepage;
import pageObjects.Homepage;
import pageObjects.Myaccountpage;
import testBase.Baseclass;

public class TC_login extends Baseclass {

		
	@Test
	public void login()
	{
		Homepage hp=new Homepage(driver);
		hp.setUsername(p.getProperty("username"));
		hp.setPassword(p.getProperty(""));
		hp.clicklogin();
		Myaccountpage acc=new Myaccountpage(driver);
		boolean targetpage=acc.isMyaccountPageexist();
		Assert.assertTrue(targetpage,"Welcome");
		
	}
  
}
