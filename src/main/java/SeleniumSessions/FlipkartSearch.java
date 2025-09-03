package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartSearch {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		driver.findElement(By.name("q")).sendKeys("macbook");
		Thread.sleep(5000);
		
		//used script setTimeout(()=>{debugger;},5000)in console to stop disappearing search drop down
		
		List<WebElement> searchList = driver.findElements(By.xpath("//div[@class='YGcVZO _2VHNef']"));
		Thread.sleep(5000);
		for(WebElement e: searchList) {
			System.out.println(e.getText());
			if((e.getText()).equals("macbook pro m4")){
				e.click();
				System.out.println("title of New Window: " + driver.getTitle());
				break;
			}
		}
		

	}

}
