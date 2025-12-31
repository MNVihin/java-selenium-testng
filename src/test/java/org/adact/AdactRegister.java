package org.adact;

import java.io.IOException;
import java.util.Date;

import org.base.BaseClass;
import org.pojo.POJORegistration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactRegister extends BaseClass {
	
	
	@BeforeMethod
	public void executionStartTime() { // starttime
		launchChromeBrwoser(getDriver());
		getDriver().get("https://adactinhotelapp.com/Register.php");

		

	}

	@AfterMethod // endtime
	public void executionEndTime() {
		Date d = new Date();
		System.out.println(d);

	}


	@AfterClass
	public static void aftConditin() {
		// quit();
	}

	@Test(groups = "Sanity")
	public void loginTestCase2() throws IOException, Throwable {
	
		POJORegistration p = new POJORegistration();
		
		sendKeys(p.getUserName(), "RajanRaj");
		sendKeys(p.getPassword(), "123456789");
		sendKeys(p.getRePassword(), "123456789");
		sendKeys(p.getFullName(), "RajanRaji");
		sendKeys(p.getEmailAddress(), "tghyujbvfregmain.com");
		click(p.getRadioButton());

		Thread.sleep(2000);

		click(p.getSubmitButton());
		Thread.sleep(1000);

		Assert.assertEquals("Invalid email, Please enter correct email.", p.getInvalidEmail().getText());

		Thread.sleep(5000);
	}

}
