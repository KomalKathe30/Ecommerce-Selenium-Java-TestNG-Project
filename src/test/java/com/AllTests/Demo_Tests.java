package com.AllTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo_Tests {
	@BeforeSuite
	public void beforesuit() {
		System.out.println("Before Suite Executed");
	}
	
	@AfterSuite
	public void aftersuite () {
		System.out.println("After Suite Executed");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("Executed Before Test");
	}

	@AfterTest
	public void aftertest() {
		System.out.println("Executed After Test");
	}

	@BeforeClass
	public void beforeclass() {
		System.out.println("Executed Before Class");
	}

	@AfterClass
	public void afterclass () {
		System.out.println("Executed After Class");
	}

	@BeforeMethod
	public void beforemethod() {
		System.out.println("Executed Before Method");
	}

	@AfterMethod
	public void aftermethod() {
		System.out.println("Executed After Method");
	}

	@Test
	public void test1() {
		System.out.println("Executed Test01");
	}

	@Test
	public void test2() {
		System.out.println("Executed Test02");
	}

	@Test
	public void test3() {
		System.out.println("Executed Test03");
	}

	@Test
	public void test4() {
		System.out.println("Executed Test04");
	}

}
