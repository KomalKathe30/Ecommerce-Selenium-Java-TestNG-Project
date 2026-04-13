package com.AllTests;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ebay.elements.ebay_Home_Page_Elements;
import com.pages.ebay_Home_Page;

import org.testng.Assert;



public class EbayHome_Sanity {
	WebDriver driver;
	
	//ebay_Home_Page_Elements HomePageElements ;
ebay_Home_Page HomePage;
	@BeforeClass
	public void BeforeClassSetup() {
		System.out.println("Before class Setup Done");
		System.out.println("Execution Starts : EbayHome Sanity Class All Tests");
	}

	@AfterClass
	public void AfterClassSetup() {
		System.out.println("After Class Setup is done");
		System.out.println("Exection Ends : EbayHome Sanity Class All Tests are Executed");
	}


	@BeforeMethod
	public void setup() throws Exception {
		System.setProperty("webdriver.chrome.driver","C://Automation2025//chromedriver-win64//chromedriver-win64//chromedriver.exe" );
		driver = new ChromeDriver ();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//HomePageElements = new ebay_Home_Page_Elements (driver);
		HomePage = new ebay_Home_Page (driver);
		
	}

	@AfterMethod
	public void teardown () {
		driver.close();
	}

	@Test
	public void empty_search_test_HardAssert() throws Exception {
		//driver.findElement(By.className("gh-search-input gh-tb ui-autocomplete-input")).sendKeys("Tablet");
		// driver.findElement(By.xpath("//input[@name=\"_nkw\"]")).sendKeys("Tablet");

		String expectedUrl = "https://www.ebay.com/n/all-categories?_nkw=&_sacat=0&_from=R40&_trksid=m570.l1313";
		String expectedtitle = "Shop by Category | eBay";

		//homepageelements.searchBtn.click();
		HomePage.clickSearchButton();

		Thread.sleep(2000);
		String newUrl = driver.getCurrentUrl();
		String newTitle = driver.getTitle();

		System.out.println(newUrl);
		System.out.println(newTitle);
		Assert.assertEquals(newUrl, expectedUrl,  "Verify Url of the new page");
		Assert.assertEquals(newTitle, expectedtitle,"Verify Title of the new page");

		Assert.assertNotEquals(newUrl, " ", " Actual should be equal to expected ");

		//Assert.assertTrue(homepageelements.searchBtn.isDisplayed(), "Search button should be Enabled");
		Assert.assertTrue(HomePage.isSearchButtonDisplayed(), "Search button should be Enabled");

		//Assert.assertFalse(driver.findElement(By.className("gh-search-button__label")).isDisplayed(), "Search button should be displayed and this assertions should get failed");
		//Assert.assertNull(newUrl);
		//Assert.assertNull(newUrl);

		Assert.assertNotNull(newUrl);
	}

	@Test
	public void empty_search_test_SoftAssert() throws Exception {

		SoftAssert Sa = new SoftAssert();
		//driver.findElement(By.className("gh-search-input gh-tb ui-autocomplete-input")).sendKeys("Tablet");
		// driver.findElement(By.xpath("//input[@name=\"_nkw\"]")).sendKeys("Tablet");

		String expectedUrl = "https://www.ebay.com/n/all-categories?_nkw=&_sacat=0&_from=R40&_trksid=m570.l1313";
		String expectedtitle = "Shop by Category | eBay";

		//homepageelements.searchBtn.click();
		HomePage.clickSearchButton();

		Thread.sleep(2000);
		String newUrl = driver.getCurrentUrl();
		String newTitle = driver.getTitle();

		System.out.println(newUrl);
		System.out.println(newTitle);
		Assert.assertEquals(newUrl, expectedUrl,  "Verify Url of the new page");
		Sa.assertEquals(newTitle, expectedtitle,  "Verify Title of the new page");

		Sa.assertNotEquals(newUrl, " ", " Actual should be equal to expected ");

		Sa.assertTrue(HomePage.isSearchButtonDisplayed(), "Search button should be Enabled");

		//Sa.assertFalse(driver.findElement(By.className("gh-search-button__label")).isDisplayed(), "Search button should be displayed and this assertions should get failed");

		Sa.assertNull(newUrl);

		Sa.assertFalse(HomePage.isSearchButtonDisplayed(), "Search button should be displayed and this assertions should get failed");

		Sa.assertNull(newUrl);

		//Assert.assertNotNull(newUrl);
	}




}


//Sa.assertAll(); //This is use for softassertions end so it fails those test which are getting failed 
/*
 * There are two types of Assertions 
 * 1. Soft Assertions , 2. Hard Assertions 
 * for Soft Assertions we have to create obj as 
 * SoftAssert objectname = new SoftAssert();
 * And need to use that objectname before the assertions 
 * 
 * *Soft Assertions are same like hard on instead Assert. we need to use objectname. (for eg. 
 * SoftAssert Sa = new SoftAssert();
 * Sa.assertTrue
 * 
 * 
 * Below are Hard Assertions 
 * There mainly 6 Assertions which use mostly they - Equals, NotEquals, True, False, Null, NotNull
 * 
 *1. Assert.assertEquals  
 *2. Assert.assertNotEquals
 *3. Assert.assertTrue
 *4. Assert.assertFalse
 *5. Assert.assertNull
 *6. Assert.assertNotNull
 *
 */
