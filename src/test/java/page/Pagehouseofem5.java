package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagehouseofem5 {
	
 WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement loginbutton;
	
	@FindBy(xpath = "//*[@id=\"CustomerEmail\"]")
	WebElement emailfield;
	
	@FindBy(xpath = "//*[@id=\"CustomerPassword\"]")
	WebElement passfield;
	
	@FindBy(xpath = "//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement signinbutton;
	
	@FindBy(xpath = "//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	WebElement collectionsmousehover;
	
	@FindBy(xpath = "//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	WebElement collectionfirstprop;
	
	@FindBy(xpath = "//button[@class='boost-sd__sorting-button']")
	WebElement sortelement;
	
	@FindBy(xpath = "//button[normalize-space()='Price descending']")
	
	WebElement sortprice;
	
	public Pagehouseofem5(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public String homepagetitle()
	{
		return driver.getTitle();
		
	}
	public void login()
	{
		loginbutton.click();
	}
	public void setvalue(String email,String pass)
	{
		emailfield.sendKeys(email);
		passfield.sendKeys(pass);
	}
	public void signin()
	{
		signinbutton.click();
	}
	public String urltitle()
	{
		return driver.getCurrentUrl();
		
	}
	public void collectionsmenu()
	{
		Actions act=new Actions(driver);
		act.moveToElement(collectionsmousehover).perform();
	}
	public void collectionproduct()
	{
		collectionfirstprop.click();
	}
	public void sorting()
	{
		sortelement.click();
		sortprice.click();
		
	}


}
	


