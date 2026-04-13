package com.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.ebay.elements.ebay_Advanced_Search_Page_Elements;
import com.ebay.elements.ebay_Home_Page_Elements;
import com.ebay.elements.ebay_Search_Result_Page_Elements;

public class ebay_Advanced_Search_Page {
	
WebDriver driver;
	
	ebay_Advanced_Search_Page_Elements AdvSearchElements ;
	ebay_Search_Result_Page_Elements SearchResultElements ;

	public  ebay_Advanced_Search_Page (WebDriver driver ) {
		this.driver = driver;
		AdvSearchElements = new ebay_Advanced_Search_Page_Elements (driver);
		SearchResultElements = new ebay_Search_Result_Page_Elements (driver);
	}
	
	/*
	 * Verify Search button is enabled
	 */
public boolean EnabledSearchButton () {
	return AdvSearchElements.AdvSearch_test4.isEnabled();
}

/*
 * Get All Category Selected Options
 */
public List<WebElement> GetAllCategorySelectedOptions () {
	return AdvSearchElements.SearchBtn_test2;
}
/*
 * Verify Logo button clicked
 */

public void LogoButtonClicked () {
	AdvSearchElements.LogoButton_test3.click();
}

/*
 * Enter Search String in Keywords Field
 */

public void EnterSearchStringinKeywordsField (String srcString) {
	AdvSearchElements.SearchNew_test4.sendKeys(srcString);
	
}

/*
 * Verify Advanced Search clicked
 */

public void AdvancedSearchClicked () {
	//AdvSearchElements.SearchNew_test4.click();
	AdvSearchElements.AdvSearch_test4.click();
	
}
	/*
	 * Verify Advanced Search clicked
	 */

	public void SearchClicked () {
		AdvSearchElements.SearchBtntest1.click();

}
}
