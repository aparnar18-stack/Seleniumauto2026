package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Loginpage;

public class Logintest extends BaseTest
{
	@Test	
	public void testValidLogin()
	{
		Loginpage lp=new Loginpage(driver);
		lp.enterusername("admin@yourstore.com");
		lp.enterusername("admin");
		lp.clicklogin();
		System.out.println("Title of page is "+ driver.getTitle());
		Assert.assertEquals(driver.getTitle(),"nopCommerce demo store. Login");
	}

}

