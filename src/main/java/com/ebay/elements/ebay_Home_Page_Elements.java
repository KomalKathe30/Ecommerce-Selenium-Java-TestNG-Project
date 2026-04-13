package com.ebay.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ebay_Home_Page_Elements {
	WebDriver driver;
	
	@FindBy(className = "gh-search-button__label")public WebElement searchBtn ;
	public ebay_Home_Page_Elements (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
