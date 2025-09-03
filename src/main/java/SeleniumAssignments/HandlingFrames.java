package SeleniumAssignments;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class HandlingFrames {

	static WebDriver driver;
	static Actions act;
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		By img = By.cssSelector("img[title = 'Vehicle-Registration-Forms-and-Examples']");
		By frame = By.xpath("//iframe[contains(@id, 'frame-one')]");
		By proposal = By.xpath("//label[contains(text(),'Proposal')]//following-sibling::input");
		By todaysDate = By.xpath("//label[contains(text(),'Today')]//following-sibling::input");
		By location = By.xpath("//label[contains(text(),'Location')]//following-sibling::input");
		By proposed = By.xpath("//label[contains(text(),'Proposed')]//following-sibling::input");
		By textArea = By.xpath("//label[contains(text(),'Description')]//following-sibling::textarea");
		By file = By.xpath("//input[@type='file']");
		By firstName = By.xpath("//label[contains(text(),'First Name')]//following-sibling::input");
		By lastName = By.xpath("//label[contains(text(),'Last Name')]//following-sibling::input");
		By streetAddress = By.xpath("//label[contains(text(),'Street Address')]//following-sibling::input");
		By addressLine2 = By.xpath("//label[contains(text(),'Address Line 2')]//following-sibling::input");
		By city = By.xpath("//label[contains(text(),'City')]//following-sibling::input");
		By state = By.xpath("//label[contains(text(),'State')]//following-sibling::select");
		By zipCode = By.xpath("//label[contains(text(),'Zip Code')]//following-sibling::input");
		By phone = By.xpath("//label[contains(text(),'Phone Number')]//following-sibling::input");
		By email = By.xpath("//label[contains(text(),'Email')]//following-sibling::input");
		By submit = By.cssSelector("#FSsubmit");
		By formSubmitSuccess = By.xpath("//h3[contains(text(),'successful')]");

		scrollToElementAndClick(img);
		Thread.sleep(4000);
		switchToFrame(frame);
		doSendKeys(proposal, "TEst123");
		
		String dateOnPage = getElement(todaysDate).getDomAttribute("value");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		
		System.out.println(dateOnPage + " as compared to " + LocalDate.now().format(formatter));
		if(dateOnPage.equals(LocalDate.now().format(formatter))) {
			System.out.println("correct date displayed");
		}
		else{
			System.out.println("Incorrect date displayed");
		}
		
		doSendKeys(location, "SeleniumTraining");
		doSendKeys(proposed, "09/21/2024");
		doSendKeys(textArea, "Learning Selenium with Java and " + "\n"  
				+ "Practicing frames right now");
		doSendKeys(file, "C:\\Users\\maliw\\OneDrive\\Desktop\\New Text Document.txt");
		doSendKeys(firstName, "Ankita");
		doSendKeys(lastName, "Maliwal");
		doSendKeys(streetAddress, "Leeds Enclave");
		doSendKeys(addressLine2, "Apt - 211");
		doSendKeys(city, "Morrisville");
		selectByVisibleText(state, "Pennsylvania");
		doSendKeys(zipCode, "54872");
		doSendKeys(phone, "9860047332");
		doSendKeys(email, "test@gmail.com");
		
		Thread.sleep(3000);
		getElement(submit).click();
	
		Thread.sleep(5000);
		System.out.println(getElement(formSubmitSuccess).getText());
	}

	public static void selectByVisibleText(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(value);	
	}
	public static void switchToFrame(By locator) {
		driver.switchTo().frame(getElement(locator));
	}
	public static void scrollToElementAndClick(By locator) {
		act = new Actions(driver);
		act.scrollToElement(getElement(locator)).click(getElement(locator)).build().perform();
	}
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
