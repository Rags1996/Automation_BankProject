package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Homepage;
import pageObjects.Myaccountpage;
import testBase.Baseclass;
import utilities.DataProviders;

public class TC_DDT extends Baseclass {
	
		@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
		public void verify_logDDT(String username,String password,String exp) {
			try {
			Homepage hp=new Homepage(driver);
			hp.setUsername(username);
			hp.setPassword(password);
			hp.clicklogin();
			Myaccountpage macc=new Myaccountpage(driver);
			boolean targetpage=macc.isMyaccountPageexist();
			
			if(exp.equalsIgnoreCase("Valid"))
					{
						if(targetpage==true)
						{
							macc.clicklogout();
							Assert.assertTrue(true);
							
						}
						else
						{
							Assert.assertTrue(false);
						}
					}
			
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetpage==true)
				{	
					macc.clicklogout();
					Assert.assertTrue(true);
					
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			
			}catch(Exception e)
			{
				Assert.fail("An execption occured : "+ e.getMessage());
			}
			
			
		}

	}

 

