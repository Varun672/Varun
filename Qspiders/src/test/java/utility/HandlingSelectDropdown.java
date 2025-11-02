package utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingSelectDropdown {
	public static Select selectDropdownOption(String month) {
		Select s=new Select(month);
		return s;
		
	}

}
