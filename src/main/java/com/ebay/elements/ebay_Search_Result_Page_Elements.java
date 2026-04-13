package com.ebay.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ebay_Search_Result_Page_Elements {
	WebDriver driver;
	@FindBy (xpath = "//span[@class=\"su-styled-text primary default\"])[3]")public WebElement  AdvSearchSecond_test4;
	public ebay_Search_Result_Page_Elements (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
}
