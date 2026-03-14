package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import page.Pagehouseofem5;

public class baseclass {
	
public static WebDriver driver;
public Pagehouseofem5 perfume;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.houseofem5.com/");
		driver.manage().window().maximize();
		 
	}
	
	@BeforeMethod
	public void objectcreation()
	{
		perfume=new Pagehouseofem5(driver);
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
	
	

}
