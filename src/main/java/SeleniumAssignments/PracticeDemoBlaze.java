package SeleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeDemoBlaze {

	public static void main(String[] args) throws Throwable {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.getTitle();
		
		driver.get("https://www.demoblaze.com/");
		Thread.sleep(5000);
		
		List<WebElement> dbList = driver.findElements(By.xpath("//div[@class='card h-100']//a[contains(@class,'hrefch')]"));

		for(WebElement e : dbList) {
			System.out.println(e.getText());
			if((e.getText()).equals("	")) {
				e.click();
				break;
			}
		}
	}

}
