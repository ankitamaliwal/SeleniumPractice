package SeleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropDownWithoutSelectClass {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://orangehrm.com/en/contact-sales");

		By countryDropDown = By.cssSelector("select[id='Form_getForm_Country']>option");
		By employeeDropDown = By.cssSelector("select#Form_getForm_NoOfEmployees>option");

		PracticeElementUtil eu = new PracticeElementUtil(driver);
		
		eu.selectDropDownValueWithoutSelectClass(countryDropDown, "Australia");
		eu.selectDropDownValueWithoutSelectClass(employeeDropDown, "200 - 1,000");

	}

}