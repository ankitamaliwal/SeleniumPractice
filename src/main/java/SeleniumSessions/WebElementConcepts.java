package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcepts {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("http://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		// Create a webElement, perform actions(click, sendKeys, getText, isDisplayed)
		
		//1st approach:
//		driver.findElement(By.id("input-email")).sendKeys("tom@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("Tom@123");
		
		//2nd approach:
		//more reusable
//		WebElement emailEle = driver.findElement(By.id("input-email"));
//		WebElement pwdEle = driver.findElement(By.id("input-password"));
//		
//		emailEle.sendKeys("tom@gmail.com");
//		pwdEle.sendKeys("Tom@123");
		
		//3rd approach: By locator
		//Server is less occupied - it is being hit only after creating webElements when needed and By locators can be maintained in advanced
		//By locators here behave as object repository
//		By email = By.id("input-email");
//		By pwd = By.id("input-password");
//		
//		WebElement emailEle2 = driver.findElement(email);
//		WebElement pwdEle2 = driver.findElement(pwd);
//		
//		emailEle2.sendKeys("tom@gmail.com");
//		pwdEle2.sendKeys("Tom@123");
//		
		//4th approach: By locator + generic util(method)
		//improved version of 3rd approach 
//		By email = By.id("input-email");
//		By pwd = By.id("input-password");
//		getElement(email).sendKeys("tom@gmail.com");
//		getElement(pwd).sendKeys("Tom@123");
		
		//5th approach: By locator + generic util(method) - getElement, sendKeys
		//improved version of 4th approach 
//		By email = By.id("input-email");
//		By pwd = By.id("input-password");
//		doSendKeys(email, "tom@gmail.com");
//		doSendKeys(pwd,"Tom@123");
		
		//6th approach: By locator + generic util(method) - getElement, sendKeys in ElementUtil class
		//improved version of 5th approach 
		By email = By.id("input-email");
		By pwd = By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(email, "tom@gmail.com");
		eleUtil.doSendKeys(pwd,"Tom@123");
	}
}
