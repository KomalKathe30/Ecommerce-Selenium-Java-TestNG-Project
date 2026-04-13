package com.pages;

import org.openqa.selenium.WebDriver;

import com.ebay.elements.ebay_Advanced_Search_Page_Elements;
import com.ebay.elements.ebay_Search_Result_Page_Elements;

public class ebay_Search_Result_Page {
	
	
WebDriver driver;
	
	//ebay_Advanced_Search_Page_Elements AdvSearchElements ;
	ebay_Search_Result_Page_Elements SearchResultElements ;

	public  ebay_Search_Result_Page (WebDriver driver ) {
		this.driver = driver;
		SearchResultElements = new ebay_Search_Result_Page_Elements (driver);
	}

	/*
	 * Get first result of title
	 */
public String GetFirstResultTitle () {
	return SearchResultElements.AdvSearchSecond_test4.getText().trim();
}
	
	
}
