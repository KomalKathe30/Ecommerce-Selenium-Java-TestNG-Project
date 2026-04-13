package com.pages;

import org.openqa.selenium.WebDriver;

import com.ebay.elements.ebay_Home_Page_Elements;

public class ebay_Home_Page {
	WebDriver driver;
ebay_Home_Page_Elements homepageelements ;

public ebay_Home_Page (WebDriver driver ) {
	this.driver = driver;
	homepageelements = new ebay_Home_Page_Elements (driver);
}

/*
 * Click Search Button
 */
public void clickSearchButton () {
	homepageelements.searchBtn.click();
}

/*
 * Verify Search Button is Enabled or Not 
 */

public boolean isSearchButtonEnabled () {
	return homepageelements.searchBtn.isEnabled();
	
}

/*
 * Verify Search Button is Displayed 
 */

public boolean isSearchButtonDisplayed () {
	return homepageelements.searchBtn.isDisplayed();
}
}
