package SeleniumAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCPP {

	static WebDriver driver;
	
	public static void main(String[] args) {
		driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://nationalenergyso--cp30qa.sandbox.my.site.com/cpp/s/login/?ec=302&startURL=%2Fcpp%2Fs%2Fproject%2Faddnewnetworkproject");
		driver.findElement(By.xpath("//button[text()='Sign in with SSO']")).click();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@data-id='email-input']")).sendKeys("sptavideepsuperuser@superrito.com");
		driver.findElement(By.id("password")).sendKeys("Test@123");
		driver.findElement(By.id("submitsignin-form")).click();
		
	}

}
