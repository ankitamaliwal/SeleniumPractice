package SeleniumAssignments;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPageFilling {

	public static void main(String[] args) {
		
		PracticeBrowserUtil brUt = new PracticeBrowserUtil();
		WebDriver driver = brUt.InitializeDriver("chrome");
		brUt.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//brUt.waitForPageLoadInSeconds(10000);
		
		String pageTitle = brUt.getPageTitle();
		PracticeVerificationUtil.verifyEquals(pageTitle, "Account Login");
		
		String currentPageUrl = brUt.getPageUrl();
		System.out.println(currentPageUrl);
		
		By login = By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input");
		By register = By.linkText("Register");
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By email = By.id("input-email");
		By telephone = By.id("input-telephone");
		By pwd = By.id("input-password");
		By pwdConfirm = By.id("input-confirm");
		By rdBtnNwsLtrSubscribeY = By.xpath("//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]/input");
		By rdBtnNwsLtrSubscribeN = By.xpath("//*[@id=\"content\"]/form/fieldset[3]/div/div/label[2]/input");
		By chckBxPrivacyPolicy = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
		By contBtn = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		By accCreationHeader = By.tagName("h1"); //"Your Account Has Been Created!"
		
		PracticeElementUtil elUt = new PracticeElementUtil(driver);
		
//		System.out.println(elUt.isElementDisplayed(register));
		elUt.doClick(register);
		elUt.doMultipleSendKeys(firstName, "Ankita", " ", "M", " ", "Selenium", " ", "Learning");
		elUt.doSingleSendKeys(lastName, "Maliwal");
		elUt.doSingleSendKeys(email, "test11.m@gmail.com");
		elUt.doSingleSendKeys(telephone, "9867547554");
		elUt.doSingleSendKeys(pwd, "Test@123");
		elUt.doSingleSendKeys(pwdConfirm, "Test@123");
		elUt.doRadioClick(rdBtnNwsLtrSubscribeN);
		elUt.doChkBtnCheck(chckBxPrivacyPolicy, true);
		elUt.doRadioClick(contBtn);
		
		brUt.waitForPageLoadInSeconds(15000);
		
		String pg2Header = elUt.doGetText(accCreationHeader);
		
		if(PracticeVerificationUtil.verifyEquals(pg2Header, "Your Account Has Been Created!")) {
			System.out.println("Account created successfully for the customer.");
		}
		else {
			System.out.println("Account creation Test Failed.");
		}
		
		
	}

}
