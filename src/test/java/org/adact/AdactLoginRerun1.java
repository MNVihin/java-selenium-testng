package org.adact;

import org.base.BaseClass;
import org.pojo.POJOLogin;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactLoginRerun1 extends BaseClass{
	
	@BeforeMethod
	private void launch() {
		launchChromeBrwoser(getDriver());
		launchUrl("https://adactinhotelapp.com/");

	}
	
	
	@Test(retryAnalyzer = Rerun.class)
	public void tc2() throws Throwable {
		
		
		POJOLogin p = new POJOLogin();
		sendKeys(p.getUsername(), "Vihin123");
		sendKeys(p.getPassword(), "Vihin1233");
		click(p.getLgnButton());
		Assert.assertEquals("https://adactinhotelapp.com/SearchHotel.php", getDriver().getCurrentUrl());
		

}
}


