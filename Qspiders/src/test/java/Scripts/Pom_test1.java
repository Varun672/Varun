package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.HandlingSelectDropdown;

public class Pom_test1 {
	@FindBy(id="id_gender1")
	private WebElement gender;
	
	@FindBy(id = "name")
	private WebElement name;
	
	@FindBy(id= "email")
	private WebElement email;
	
	@FindBy(name="password")
	private WebElement psw;
	
	@FindBy(id= "days")
	private WebElement day;
	
	@FindBy(id= "months")
	private WebElement month;
	
	@FindBy(id= "years")
	private WebElement year;
	
	@FindBy(name= "newsletter")
	private WebElement letter;
	
	@FindBy(name= "optin")
	private WebElement opt;
	
	@FindBy(id= "first_name")
	private WebElement fstname;

	@FindBy(id= "last_name")
	private WebElement lstname;
	
	@FindBy(id= "company")
	private WebElement cmy;
	
	@FindBy(id= "address1")
	private WebElement add1;
	
	@FindBy(id= "country")
	private WebElement ctry;
	
	@FindBy(id= "state")
	private WebElement ste;
	
	@FindBy(id="city")
	private WebElement city;
	
	@FindBy(id="zipcode")
	private WebElement code;
	
	@FindBy(id="mobile_number")
	private WebElement number;
	
	@FindBy(xpath="//button[text()='Create Account']")
	private WebElement createaccbtn;

	Pom_test1 (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void gender()
	{
		gender.click();
	}
	public void name()
	{
		name.sendKeys("Varun");
	}
	public void email()
	{
		email.sendKeys("varunmamani03@gmail.com");
	}
	public void password()
	{
		psw.sendKeys("Varun@1234");
	}
	public void days()
	{
		day.sendKeys("11");
	}
	public void month()
	{
		month.sendKeys("february");
	}
	public void year()
	{
		year.sendKeys("2003");
	}
	public void letter()
	{
		letter.click();
	}
	public void optin()
	{
		opt.click();
	}
	public void fstname()
	{
		fstname.sendKeys("varun");
	}
	public void lstname()
	{
		 lstname.sendKeys("mamani");
	}
	public void company()
	{
		cmy.sendKeys("Qspiders");
	}
	public void address()
	{
		add1.sendKeys("NTTF");
	}
	public void country()
	{
		ctry.click();
	}
	public void state()
	{
		ste.sendKeys("Karnataka");
	}
	public void city()
	{
		city.sendKeys("Banagalore");
	}
	public void zicode()
	{
		code.sendKeys("560073");
	}
	public void number()
	{
		number.sendKeys("9686635797");
	}
	public void button()
	{
		createaccbtn.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void selectDropdown(String day,String month,String year,String country)
	{
		HandlingSelectDropdown.selectDropdownOption(day).selectByValue(day);
		HandlingSelectDropdown.selectDropdownOption(month).selectByVisibleText(month);
		HandlingSelectDropdown.selectDropdownOption(year).selectByVisibleText(year);
		HandlingSelectDropdown.selectDropdownOption(country).selectByValue(country);
		
		
	}
	
	
	
}
