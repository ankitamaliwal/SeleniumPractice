package SeleniumAssignments;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookDropdownSelect {

	static WebDriver driver;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		PracticeElementUtil eu = new PracticeElementUtil(driver);
		
		By dobDaySelect = By.xpath("//select[@name='birthday_day']"); //xpath
		By dobMonthSelect = By.cssSelector("select[id='month']"); //cssSelector
		By dobYearSelect = By.xpath("//select[@id='year']");

		Select dayDropdown = eu.getSelectDropdown(dobDaySelect);
		Select monthDropdown = eu.getSelectDropdown(dobMonthSelect);
		Select yearDropdown = eu.getSelectDropdown(dobYearSelect);		
		
		System.out.println("Default selected option in Day dropdown: " + eu.getFirstSelectedvalue(dobDaySelect));
		System.out.println("Default selected option in Month dropdown: " + eu.getFirstSelectedvalue(dobMonthSelect));
		System.out.println("Default selected option in Year dropdown: " + eu.getFirstSelectedvalue(dobYearSelect));
		
		eu.doSelectByIndex(dobDaySelect, 14);
		
		eu.doSelectByVisibleText(dobMonthSelect, "Apr");
		
		eu.doSelectByValue(dobYearSelect, "1990");
		
		List<String> dayList = eu.getDropDownValuesList(dobDaySelect);
		System.out.println(dayList);
		System.out.println("--------------------");
		
		List<String> monthList = eu.getDropDownValuesList(dobMonthSelect);
		System.out.println(monthList);
		System.out.println("--------------------");
		
		List<String> yearList = eu.getDropDownValuesList(dobYearSelect);
		System.out.println(yearList);
		System.out.println("--------------------");
	}	
}
