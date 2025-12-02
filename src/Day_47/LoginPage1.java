package Day_47;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 {

WebDriver driver;
	
	//Constructors 
	LoginPage1(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);	//Mandatory
	}
	
	//Locators 
	/*
	By txt_username_loc=By.xpath("//input[@id='UserName']");
	By txt_password_loc=By.xpath("//input[@id='Password']");
	By btn_login_loc=By.xpath("//button[@id='Login']");
	*/

	//@FindBy (xpath="//input[@id='UserName']") WebElement txt_username;
	
	@FindBy(how=How.XPATH, using="//input[@id='UserName']") WebElement txt_username;
	@FindBy (xpath="//input[@id='Password']") WebElement txt_password;
	@FindBy (xpath="//button[@id='Login']") WebElement btn_login;

	@FindBy (tagName="a")
	List<WebElement> Links;
	
	
	//Action Methods 
	
	public void setUserName(String user)
	{
		txt_username.sendKeys(user);
	}

	public void setPassword(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void clickLogin()
	{
		btn_login.click();
	}
	
	
	
}
