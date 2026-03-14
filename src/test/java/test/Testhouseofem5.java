package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.baseclass;

public class Testhouseofem5 extends baseclass{
	@Test(priority = 1)
	public void titleverification()
	{
		String actual= perfume.homepagetitle();
		String expected="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		Assert.assertEquals(actual, expected);
	}
	@Test(priority = 2)
	public void loginverification()
	{
		perfume.login();
	}
	@Test(priority = 3)
	public void loginprocess()
	{
		perfume.setvalue("Demouserbot07@gmail.com", "123123");
	}
	@Test(priority = 4)
	public void signin()
	{
		perfume.signin();
	}
	@Test(priority = 5)
	public void urlverification()
	{
		String actualurl= perfume.urltitle();
		String expectedurl="https://www.houseofem5.com/account";
		Assert.assertEquals(actualurl, expectedurl);
	}
	@Test(priority = 6)
	public void collections()
	{
		perfume.collectionsmenu();                        
	}
	@Test(priority = 7)
	public void collectionsitem()
	{
		perfume.collectionproduct();
	}
	@Test(priority = 8)
	public void sortby() 
	{
		perfume.sorting();
	}
	
	 

}
