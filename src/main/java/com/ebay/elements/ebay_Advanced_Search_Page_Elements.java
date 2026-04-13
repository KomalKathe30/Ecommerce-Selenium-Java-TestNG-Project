package com.ebay.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ebay_Advanced_Search_Page_Elements {
	WebDriver driver;
	@FindBy (css = ".btn.btn--primary[data-marko='{\\\"onclick\\\":\\\"handleClick s0-1-20-4[0]-9 false\\\",\\\"onkeydown\\\":\\\"handleKeydown s0-1-20-4[0]-9 false\\\",\\\"onfocus\\\":\\\"handleFocus s0-1-20-4[0]-9 false\\\",\\\"onblur\\\":\\\"handleBlur s0-1-20-4[0]-9 false\\\"}']") public WebElement SearchBtntest1 ;
	//@FindBy (css = "select#e1-1>option") WebElement SearchBtn_test2 ;
	@FindBy (id = "gh-logo") public WebElement LogoButton_test3;
	@FindBy (id = "_nkw") public WebElement SearchNew_test4;
	@FindBy (xpath = "button[@class='btn btn--primary'])[2]")public WebElement  AdvSearch_test4;
	
	@FindBy (css = "select#e1-1>option") public List<WebElement> SearchBtn_test2;
	
public ebay_Advanced_Search_Page_Elements (WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}
}