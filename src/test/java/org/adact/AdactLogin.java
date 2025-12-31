package org.adact;

import java.io.IOException;
import java.util.Date;

import org.base.BaseClass;
import org.pojo.POJOLogin;
import org.pojo.POJORegistration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactLogin extends BaseClass {
	
	
	
	@BeforeMethod(alwaysRun=true)
    public void l() {
		launchChromeBrwoser(getDriver());
		getDriver().get("https://adactinhotelapp.com/Register.php");

    }
	@AfterMethod  //endtime
	public void executionEndTime() {
		Date d=new Date();
		System.out.println(d);

	}
	
	
	
	@AfterClass
	public static void aftConditin() {
		//quit();
	}
	@Test
	public void tc1() throws IOException, Throwable {
	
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

	
	
	@Test(groups = "Sanity")
	public void tc2() throws Throwable {
		
		
		POJOLogin p = new POJOLogin();
		sendKeys(p.getUsername(), "Vihin123");
		sendKeys(p.getPassword(), "Vihin123");
		click(p.getLgnButton());
		Thread.sleep(10000);
		Assert.assertEquals("https://adactinhotelapp.com/SearchHotel.php", getDriver().getCurrentUrl());
		Thread.sleep(4000);

}
}
