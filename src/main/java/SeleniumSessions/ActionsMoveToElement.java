package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import SeleniumAssignments.PracticeElementUtil;

public class ActionsMoveToElement {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		//driver.get("https://www.spicejet.com/");
		Thread.sleep(2000);
//		Actions act = new Actions(driver);	
//		By menuLevel1 = By.xpath("(//div[text() = 'SpiceClub'])[1]");
//		By menuLevel2 = By.xpath("//div[text() = 'Our Program']");
		
		//locator for  'Shop By Category'
		By menuLevel1 = By.xpath("(//span[text() = 'Shop by'])[2]");
//		By menuLevel2 = By.linkText("Fashion");
//		By menuLevel3 = By.linkText("Kids Apparel");
//		By menuLevel4 = By.linkText("Girls");
		
//		Thread.sleep(2000);
//		act.moveToElement(driver.findElement(menuLevel2)).perform();
//		Thread.sleep(2000);
//		act.moveToElement(driver.findElement(menuLevel3)).perform();
//		Thread.sleep(2000);
//		driver.findElement(menuLevel4).click();
		
//		menuSubMenuHandlingLevel4(menuLevel1, menuLevel2, menuLevel3, menuLevel4);
		
		PracticeElementUtil eu = new PracticeElementUtil(driver);
		//click on 'Shop By Category'
		eu.doClick(menuLevel1);
		
		//locator for second level menu 
		By menuLevel2 = By.xpath("//div[@id='headlessui-menu-items-:Rimkj6:']//ul[contains(@class,'bg-darkOnyx-800')]/li");
		
		//collecting all elements of second level menu under a list
		List<WebElement> menuL2 = eu.getElements(menuLevel2);
		for(WebElement e: menuL2) {
			System.out.println(e.getText() + " >> ");
			eu.moveToElement(e);
//			if(e.getText().equalsIgnoreCase("Pharmacy & Wellness")) {
//				break;
//			}
		}
//		eu.menuSubMenuHandlingLevel2(menuLevel1, menuLevel2, "hoverOver");
//		eu.menuSubMenuHandlingLevel4(menuLevel1, menuLevel2, menuLevel3, menuLevel4, "click");
		
	}
	
//	public static void menuSubMenuHandlingLevel4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4) throws InterruptedException {
//		getElement(menuLevel1).click();
//		Actions act = new Actions(driver);
//		Thread.sleep(2000);
//		act.moveToElement(getElement(menuLevel2)).perform();
//		Thread.sleep(2000);
//		act.moveToElement(getElement(menuLevel3)).perform();
//		Thread.sleep(2000);
//		getElement(menuLevel4).click();
//	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
