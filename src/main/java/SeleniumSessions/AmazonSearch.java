package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class AmazonSearch {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		driver.findElement(By.xpath(null));
//		driver.get("https://www.amazon.com/");
//		driver.findElement(By.xpath("//button")).click();
//		Thread.sleep(5000); //af
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("macbook");
//		Thread.sleep(5000);
//		List<WebElement> searchList = driver.
//										findElements(By.
//												xpath("//div[contains(@class,'s-suggestion-ellipsis-direction')]"));
//		Thread.sleep(5000);
//		System.out.println(searchList);
//		for(WebElement e : searchList) {
//			if((e.getText()).equals("macbook pro m4")) {
//				e.click();
//				System.out.println("Next Window Title: " + driver.getTitle());
//				break;
//			}
//			//System.out.println(e.getAttribute("aria-label")); //also working fine
//		}

	}

}
