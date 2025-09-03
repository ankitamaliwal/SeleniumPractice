package SeleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {

	static WebDriver driver;
	
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("http://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By links = By.tagName("a");
		By imgs = By.tagName("img");
		
		System.out.println("Total number of links - " + getElementsCount(links));
		List<String> linksTextNotNull = getElementsTextList(links);
		//System.out.println(linksTextNotNull);
		
		for(String e: linksTextNotNull) {
			System.out.println(e);
		}
		
//		List<String> expectedList = Arrays.asList("Login", "Register", "Newsletter", "Order History", "About Us");
//		if (linksTextNotNull.containsAll(expectedList)) {
//			System.out.println("Test Passed");
//		}
	}

	public static List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();
		for(WebElement e : eleList) {
			if(e.getText().length() != 0) {
				eleTextList.add(e.getText());
			}
		}
		return eleTextList;
	}
	
	public static int getElementsCount(By locator) {
		return getElements(locator).size();
	}
	
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
}
