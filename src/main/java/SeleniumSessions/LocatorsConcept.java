package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {

	//8 Locators: id, name, className, xpath, cssSelector, linkText, partialLinkText, tagName
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//1. id - unique attribute -- I
//		driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("test@123");		
		
//		//2. name - can be duplicate -- II
//		driver.findElement(By.name("email")).sendKeys("test@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("test@123");

		//3. classNam - can be duplicate -- III
		//will use only if className is unique
//		driver.findElement(By.className("input-lg")).sendKeys("test@gmail.com");
//		driver.findElement(By.className("img-responsive")).click();
		
//		By search = By.className("input-lg");
//		By img = By.className("img-responsive");
//		doClick(img);
		
//		4. xPath: not an attribute; its the address of the element in the DOM -- IV
		//to be used, when above 3 are not available
//		driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("test@gmail.com");
//		driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("test123");
//		driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input")).click();
		
//		By email = By.xpath("//*[@id=\"input-email\"]");
//		By pwd = By.xpath("//*[@id=\"input-password\"]");
//		By login = By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input");
//		
//		doSendKeys(email, "test@gmail.com");
//		doSendKeys(pwd, "test123");
//		doClick(login);

//		5. cssSelector: its not an attribute;  -- V 
//		driver.findElement(By.cssSelector("#input-email")).sendKeys("test@gmail.com");;
//		driver.findElement(By.cssSelector("#input-password")).sendKeys("test123");
//		driver.findElement(By.cssSelector("#content > div > div:nth-child(2) > div > form > input")).click();
		
//		By email = By.cssSelector("#input-email");
//		By pwd = By.cssSelector("#input-password");
//		By login = By.cssSelector("#content > div > div:nth-child(2) > div > form > input");
//		
//		doSendKeys(email, "test@gmail.com");
//		doSendKeys(pwd, "test123");
//		doClick(login);
		
//		6. 	LinText : only for links -- VI
//			link: htmltag: <a>
//		driver.findElement(By.linkText("About Us")).click();
//		driver.findElement(By.linkText("Forgotten Password")).click();
		
//		By forgotPwdLink = By.linkText("Forgotten Password");
//		doClick(forgotPwdLink);
		
//		7. partialLinkText: only for links -- VII
//		   mostly used, when you have a very big text on the link		
//		driver.findElement(By.partialLinkText("Forgotten")).click();
		
		//8. tagName -- VIII
//		String header = driver.findElement(By.tagName("h2")).getText();
//		System.out.println(header);

		By pageHeader = By.tagName("h2");
		String header = doElementGetText(pageHeader);
		System.out.println(header);
		
		
	}

	public static void doClick(By locator) {
		getElement(locator).click();
	}
	
	public static String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
	
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	
}
