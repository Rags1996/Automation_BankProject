package testcases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Homepage;
import pageObjects.Registerpage;
import testBase.Baseclass;

public class TC_register extends Baseclass
{
	@Test
	public void Register()
	{
		logger.info("-------------Starting of homepage-------------");
		Homepage hp=new Homepage(driver);
		hp.clickRegister();
		logger.info("--------starting off Register page--------");
		Registerpage rp=new Registerpage(driver);
		rp.firstname("Raghav");
		rp.lastname("Jain	");
		rp.addressName("shakti nagar");
		rp.cityName("delhi");
		rp.stateName("delhi");
		rp.zipcodeNum("110007");
		rp.phoneNum("8447237799");
		rp.ssnName("aasssttt");
		rp.usernameName("superraghav");
		rp.custPass("Suraghav@123");
		rp.confPass("Suraghav@123");
		rp.clickRegister();
		String expectedtitle="ParaBank | Customer Created";
		String actualtitle=driver.getTitle();
		
		if(expectedtitle.equals(actualtitle))
		{
			System.out.print("test case pass");
			Assert.assertEquals(expectedtitle, actualtitle);
		}
		else
		{
			System.out.print("test case fail");
			
		}
		logger.info("---------------End of HomePage----------------");
		
	}
}