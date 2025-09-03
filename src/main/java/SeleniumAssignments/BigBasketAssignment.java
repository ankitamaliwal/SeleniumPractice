package SeleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BigBasketAssignment {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bigbasket.com/");
		
		Thread.sleep(2000);
		
		//locator for  'Shop By Category'
		By menuLevel1 = By.xpath("(//span[text() = 'Shop by'])[2]");
		
		PracticeElementUtil eu = new PracticeElementUtil(driver);
		
		//click on 'Shop By Category'
		eu.doClick(menuLevel1);
		
		//locator for second level menu 
		By menuLevel2 = By.xpath("//div[@id='headlessui-menu-items-:Rimkj6:']//ul[contains(@class,'bg-darkOnyx-800')]/li");
		//locator for third level menu 
		By menuLevel3 = By.xpath("//div[@id='headlessui-menu-items-:Rimkj6:']//ul[contains(@class,'bg-silverSurfer-200')]/li/a");
		//locator for fourth level menu 
		By menuLevel4 = By.xpath("//div[@id='headlessui-menu-items-:Rimkj6:']//ul[contains(@class,'bg-white')]/li/a");
		
		//collecting all elements of second level menu under a list
		List<WebElement> menuL2 = eu.getElements(menuLevel2);
		
		
		for(WebElement e: menuL2) {
			System.out.println(e.getText() + " >> ");
			eu.moveToElement(e);
			Thread.sleep(1000);
			
			//collecting all elements of third level menu under a list
			List<WebElement> menuL3 = eu.getElements(menuLevel3);
			for(WebElement e1: menuL3) {
				System.out.print(e1.getText() + " >> ");
				eu.moveToElement(e1);
				Thread.sleep(1000);
				
				//collecting all elements of fourth level menu under a list
				List<WebElement> menuL4 = eu.getElements(menuLevel4);
				for(WebElement e2: menuL4) {
					System.out.print(e2.getText() + " >> ");
				}
			System.out.println();
		}
		System.out.println();
		
	}
	

}
}