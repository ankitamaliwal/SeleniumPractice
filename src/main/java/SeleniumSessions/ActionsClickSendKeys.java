package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import SeleniumAssignments.PracticeElementUtil;

public class ActionsClickSendKeys {
	
	static WebDriver driver;
	
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By email = By.cssSelector("#input-email");
		By pwd = By.cssSelector("#input-password");
		By login = By.cssSelector("input[value = 'Login']");
		By register = By.linkText("Register");
		By firstName = By.cssSelector("#input-firstname"); 
		
		Actions act = new Actions(driver);
//		act.sendKeys(driver.findElement(email), "test123@gmai.com").perform();
//		act.sendKeys(driver.findElement(pwd), "Test@123").perform();
//		act.click(driver.findElement(login)).perform();
		
		PracticeElementUtil peu = new PracticeElementUtil(driver);
		
		peu.doActionsSendKeys(email,"test123@gmai.com");
		peu.doActionsSendKeys(pwd,"Test@123");
		peu.doActionsClick(login);
		peu.doClick(register);
		
		String name = "Ankita Maliwal";
//		char nameArray[] = name.toCharArray();
//		for(char ch : nameArray) {
//			act
//				.sendKeys(driver.findElement(firstName), String.valueOf(ch))
//					.pause(1000)
//						.perform();
//		}
		peu.doSendKeysWithPause(firstName,"Good Morning");
		
	}
	
	
}
