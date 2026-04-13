package com.AllTests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ebay.elements.ebay_Advanced_Search_Page_Elements;
import com.ebay.elements.ebay_Search_Result_Page_Elements;
import com.pages.ebay_Advanced_Search_Page;
import com.pages.ebay_Search_Result_Page;

public class Ebay_Advance_Search_Sanity {
	WebDriver driver;
	
	//ebay_Advanced_Search_Page_Elements AdvSearchElements ;
	//ebay_Search_Result_Page_Elements SearchResultElements ;
	
	ebay_Advanced_Search_Page AdvSearchPage;
	ebay_Search_Result_Page AdvSearchResultPage;
	
	@BeforeMethod
	public void setup() throws Exception {
		System.setProperty("webdriver.chrome.driver","C://Automation2025//chromedriver-win64//chromedriver-win64//chromedriver.exe" );
		driver = new ChromeDriver ();
		driver.get("https://www.ebay.com/sch/ebayadvsearch");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//AdvSearchElements = new ebay_Advanced_Search_Page_Elements (driver);
		//SearchResultElements = new ebay_Search_Result_Page_Elements (driver);
		
		AdvSearchPage  = new ebay_Advanced_Search_Page (driver);
		AdvSearchResultPage = new ebay_Search_Result_Page (driver);
	}

	@AfterMethod
	public void teardown () {
		driver.close();
	}

	@Test
	public void advanced_search_test() throws Exception {
		
		String expectedUrl = "https://www.ebay.com/n/all-categories";
		String expectedtitle = "Shop by Category | eBay";

		//driver.findElement(By.className("class=\"btn btn--primary\"")).click();
		//WebElement searchBtn = AdvSearchPage.SearchBtntest1;
		//Assert.assertTrue(searchBtn.isEnabled());
		
		Assert.assertTrue(AdvSearchPage.EnabledSearchButton());
		
		//searchBtn.click();
		AdvSearchPage.SearchClicked();

		Thread.sleep(2000);
		String newUrl = driver.getCurrentUrl();
		String newTitle = driver.getTitle();

		System.out.println(newUrl);
		System.out.println(newTitle);
		Assert.assertEquals(newUrl, expectedUrl,  "Verify Url of the advanced search page");
		Assert.assertEquals(newTitle, expectedtitle,  "Verify Title of the advanced search page");

	}
	
	
	@Test
	public void category_options_in_ascending_order_test() {
		//List<WebElement> category_options = AdvSearchElements.SearchBtn_test2;
		List<WebElement> category_options = AdvSearchPage.GetAllCategorySelectedOptions();

		List<String>arr1 = new ArrayList<String>();
		for (WebElement option: category_options ) {
			arr1.add(option.getText());
		}
		
		List<String>arr2 = new ArrayList<String>(arr1);
		Collections.sort(arr2);
		System.out.println("Actual List:" + arr1);
		System.out.println("Sorted List:" + arr2);
		Assert.assertTrue(arr1.equals(arr2), "Verify Category Items Sorted");
		
	}
	
	@Test
	public void Logobutton () {
		
		String expectedurl = "https://www.ebay.com/";
		String expectedtitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";
		//AdvSearchElements.LogoButton_test3.click();
		
		AdvSearchPage.LogoButtonClicked();
		
		String newUrl = driver.getCurrentUrl();
		String newtitle = driver.getTitle();
		
		Assert.assertEquals(newUrl, expectedurl, "new url and expected url is matched");
		Assert.assertEquals(newtitle, expectedtitle, "new title and expected title is matched");
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
	}
	
	@Test
	public void searchspecifickeyword () throws InterruptedException {
		String Keyword1 = "unlocked";
		String Keyword2= "ios";
		String SearchString = Keyword1 + " " + Keyword2;
		
		
		//AdvSearchElements.SearchNew_test4.sendKeys(SearchString);
		//AdvSearchElements.AdvSearch_test4.click();
		
		
		AdvSearchPage.EnterSearchStringinKeywordsField(SearchString);
		AdvSearchPage.AdvancedSearchClicked();
		
		Thread.sleep(2000);
		
		//WebElement firstResult =SearchResultElements.AdvSearchSecond_test4 ;
		
		//WebElement firstResult =AdvSearchResultPage.GetFirstResultTitle();

		//String firstResultTitle = firstResult.getText().trim();
		
		String firstResultTitle = AdvSearchResultPage.GetFirstResultTitle();
		
		Assert.assertTrue(firstResultTitle.toLowerCase().contains(Keyword1), "Result Title Contains First Keyword" + Keyword1);
		Assert.assertTrue(firstResultTitle.toLowerCase().contains(Keyword2), "Result Title Contains Second Keyword" + Keyword2);

	}
}
	




