package SeleniumAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Practice {

	static WebDriver driver;
	
	public static void main(String[] args) throws Exception {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		
		//move to a specific element using actions class
		act.scrollToElement(driver.findElement(By.xpath("//li[@class = 'nav_first']/a[text() = 'Careers']")))
			.click(driver.findElement(By.xpath("//li[@class = 'nav_first']/a[text() = 'Careers']")))
				.perform();
		
		//scroll to footer
		act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
	}

}
