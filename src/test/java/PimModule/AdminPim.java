package PimModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPim {
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_plus;
	@FindBy(xpath = "//input[@class= 'oxd-input oxd-input--active orangehrm-firstname']")
	private WebElement firstname;
	@FindBy(xpath = "(//input[@class= 'oxd-input oxd-input--active orangehrm-middlename'])[2]")
	private WebElement middlename;
	@FindBy(xpath = "//input[@class= 'oxd-input oxd-input--active orangehrm-lastname']")
	private WebElement lastname;
	@FindBy(xpath = "//button[@class= 'oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	private WebElement save ;
	
	public  AdminPim(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement addPluse()
	{
		return add_plus;
	}
	public WebElement FirstName()
	{
		return firstname;
	}
	public WebElement MiddleName()
	{
		return middlename;
	}
	public WebElement LastName()
	{
		return lastname;
	}
	public WebElement Save()
	{
		return save;
	}
	
}
