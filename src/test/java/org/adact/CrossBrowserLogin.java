package org.adact;

import org.base.BaseClass;
import org.pojo.POJOLogin;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserLogin extends BaseClass {
	
	
	@Parameters({"browsername"})
	@Test
	public void tc2(String browser) throws Throwable {
		
		if(browser.equals("chrome")) {
			launchChromeBrwoser(getDriver());
			
		} else if (browser.equals("firefox")) {
			launchFirefoxBrwoser(getDriver());
			
		}else if (browser.equals("edge")) {
			launchEdgeBrwoser(getDriver());
			
		}
		launchUrl("https://adactinhotelapp.com/");

		POJOLogin p = new POJOLogin();
		sendKeys(p.getUsername(), "Vihin123");
		sendKeys(p.getPassword(), "Vihin123");
		click(p.getLgnButton());
		Thread.sleep(4000);
		Assert.assertEquals("https://adactinhotelapp.com/SearchHotel.php",
				getDriver().getCurrentUrl());

	}

}
