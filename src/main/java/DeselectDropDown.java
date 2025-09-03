import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectDropDown {
	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://html.com/attributes/select-multiple/");
		
		By dropdown = By.xpath("//select[@multiple]");
		Select select = new Select(driver.findElement(dropdown));
		if(select.isMultiple()) {
		select.selectByValue("American");
		select.selectByIndex(4);
		select.selectByVisibleText("James's flamingo");
		select.selectByContainsVisibleText("flamingo");

		Thread.sleep(3000);
		select.deselectByIndex(0);
		
		Thread.sleep(2000);
		select.deselectByValue("American");
		
		Thread.sleep(2000);
		select.deselectByVisibleText("James's flamingo");
		
		Thread.sleep(2000);
		select.deSelectByContainsVisibleText("Chilean");
		
		Thread.sleep(2000);
		select.deselectAll();
		}
	}

}
