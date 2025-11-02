package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_test {
	
	@FindBy(xpath="//a[text()='Home']")
	private WebElement Homepage;
	
	@FindBy(xpath = "//a[text()=' Signup / Login']")
	private WebElement log;

	

	Pom_test (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public void Homepage()
	{
		Homepage.isDisplayed();
	}
	public void Login()
	{
		log.click();
	}
}




