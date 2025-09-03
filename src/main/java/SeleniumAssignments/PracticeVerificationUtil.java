package SeleniumAssignments;

public class PracticeVerificationUtil {

	public static boolean verifyEquals(String actualValue, String expectedValue) {
		if(actualValue.equals(expectedValue)) {
			System.out.println("Test Passed: actual value '" + actualValue + "' is same as the expected value '" + expectedValue + "'");
			return true;
		}
		else {
			System.out.println("Test Failed: actual value '" + actualValue + "' is NOT same as the expected value '" + expectedValue + "'");
			return false;
		}
	}
}
