package SeleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsAccessibilityTabSequence {

	static WebDriver driver;
	
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		WebElement element=null;
		
		List<String> ls = Arrays.asList("abc", "def", "ghi");
		Set<String> s =  new HashSet<String>(ls);
		List<String> ls1 = new ArrayList<String>(s);
		
	
		//Implicit Wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
//		driver.manage().timeouts().pageLoadTimeout(Duration.ofHours(2));
		
		//Explicit Wait
//		WebDriverWait wt = new WebDriverWait(driver,Duration.ofSeconds(100));
//		wt.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
		
		//FluentWait
//		FluentWait wt1 = new FluentWait(driver)
//				.withTimeout(Duration.ofSeconds(100))
//				.pollingEvery(Duration.ofMinutes(1))
//				.ignoring(NoSuchElementException.class);
//		wt1.until(ExpectedConditions.visibilityOf(element));

		driver.findElement(By.xpath("//button[text() = 'Continue shopping']")).click();
		
		//wt.withTimeout(Duration.of(0, null)).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
		//wt1.withTimeout(Duration.ofMinutes(0)).pollingEvery(Duration.ofNanos(0)).until(ExpectedConditions.elementToBeClickable(element));
		Actions act = new Actions(driver);
		act.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("apple macbook")
			.pause(200)
			.sendKeys(Keys.ENTER)
			.build().perform();
	}

}
