package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextFieldValue {
	static WebDriver driver = new ChromeDriver();
	public static void main(String[] args) {


		
		driver.get("http://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
		By email = By.id("input-email");
		System.out.println(getElementDOMPropertyValue(email, "value"));
		//System.out.println(driver.findElement(By.id("input-email")).getDomProperty("value"));
	}
	
	public static String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
		
	public static WebElement getElement(By locator){
		return driver.findElement(locator);
	}
}
