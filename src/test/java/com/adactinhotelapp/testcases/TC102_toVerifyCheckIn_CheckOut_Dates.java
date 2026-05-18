package com.adactinhotelapp.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.adactinhotelapp.constants.AppConstants;
import com.adactinhotelapp.pageobjects.LoginPage;
import com.adactinhotelapp.pageobjects.SearchHotelPage;
import com.adactinhotelapp.testbase.BaseTest;
import com.aventstack.chaintest.plugins.ChainTestListener;

import io.qameta.allure.Allure;

@Test()
public class TC102_toVerifyCheckIn_CheckOut_Dates extends BaseTest {
	
	public void verifyingChkInAndChkOutDates() {
		ChainTestListener.log("Test TC102_toVerifyCheckIn_CheckOut_Dates has started");
		Allure.step("Test TC102_toVerifyCheckIn_CheckOut_Dates has started");


		//to login
		LoginPage lp = new LoginPage(driver);

		lp.usernameInput(prop.getProperty("username"));
		lp.passwordInput(prop.getProperty("password"));
		lp.loginButton();
		
		Allure.label("Logged into home page", null);

		//ChainTestListener.log("Logged into home page");
		Allure.step("Logged into home page");
		


		Assert.assertEquals(getTitleofPage(), AppConstants.SEARCH_HOTEL_PAGE_TITLE);
		
		
		ChainTestListener.log("Test TC101_ToVerifyValidLoginDetails has ended");
		//Allure.label("Test TC101_ToVerifyValidLoginDetails has ended", null);
		Allure.step("Test TC101_ToVerifyValidLoginDetails has ended");
		
		
		SearchHotelPage hotelPage = new SearchHotelPage(driver);
		hotelPage.location(prop.getProperty("location"));

	    hotelPage.hotel(prop.getProperty("hotel"));
	    
	    hotelPage.roomType(prop.getProperty("roomType"));
	    
	    hotelPage.numOfRooms(prop.getProperty("rooms"));
	    
	    hotelPage.chkInDateClear();
	    hotelPage.chkInDate(prop.getProperty("chkInDate"));
	    
	    hotelPage.chkOutClear();
	    
	   
	    hotelPage.chkOutDate(prop.getProperty("outDate"));
	    
	    hotelPage.adultsPerRoom(prop.getProperty("adultsPerRoom"));
	    
	    hotelPage.childrenPerRoom(prop.getProperty("childrenPerRoom"));
	    
	    hotelPage.SearchButton();
	    
	    Assert.assertEquals(hotelPage.getErroeMSG(), AppConstants.SEARCH_HOTEL_PAGE_ERROR_MSG_For_chkInChkOutDates);

	    ChainTestListener.log("Test TC102_toVerifyCheckIn_CheckOut_Dates has ended");
		Allure.step("Test TC102_toVerifyCheckIn_CheckOut_Dates has ended");


	}
}
