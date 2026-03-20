package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AnalyticsPage;
import pageObjects.BasePage;
import pageObjects.HeaderSection;
import pageObjects.HomePage;
import testBase.BaseClass;

public class HeaderCheck extends BaseClass {
	
	private HeaderSection hs;
	private BasePage bp;
	private HomePage hp;
	private AnalyticsPage ap;
	
	@BeforeClass
	public void inits() {
		hs= new HeaderSection(getDriver());
		bp= new BasePage(getDriver());
		ap= new AnalyticsPage(getDriver());
		hp= new HomePage(getDriver());
		
	}
	
	@Test(priority=1)
	public void headerCheck() {
		boolean headingCheck= hs.checkHeading();
		Assert.assertTrue(headingCheck);
	}
	
	@Test(priority=2)
	public void homeNavigationCheck() {
		hs.clickHome();
		boolean homeCheck= hp.checkHomeNavigation();
		Assert.assertTrue(homeCheck);
	}
	
	@Test(priority=3)
	public void analyticsNavigationCheck() {
		hs.clickAnalytics();
		boolean analyticsCheck= ap.checkAnalyticsNavigationForFirstTime();
		Assert.assertTrue(analyticsCheck);
		hs.clickHome();
	}
	
	@Test(priority=4)
	public void ThemeCheck() {
		boolean lightCheck= bp.checkLightTheme();
		Assert.assertTrue(lightCheck);
		
		hs.ThemeChange();
		
		boolean darkCheck= bp.checkDarkTheme();
		Assert.assertTrue(darkCheck);
		hs.clickHome();
	}
	
}
