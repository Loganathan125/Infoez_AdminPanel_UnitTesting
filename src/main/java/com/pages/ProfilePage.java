package com.pages;

import javax.management.Notification;

import org.openqa.selenium.By;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidBy;

public class ProfilePage {
	private ElementUtilis utils;
	private By signin = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sign in\")");
	private By Username = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter email\")");
	private By Password = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter password\")");
	private By LoginBtn = AppiumBy.androidUIAutomator("new UiSelector().description(\"Login\")");
	private By profile = AppiumBy.androidUIAutomator("new UiSelector().text(\"Profile\")");
	private By adminControlCenter = AppiumBy.androidUIAutomator("new UiSelector().text(\"Admin control center\")");
	private By BusiessModeration = AppiumBy.androidUIAutomator("new UiSelector().text(\"Business moderation\")");
	private By approval = AppiumBy.androidUIAutomator("new UiSelector().text(\"Businesses awaiting approval\")");
	private By claims = AppiumBy.androidUIAutomator("new UiSelector().text(\" Claims \")");
	private By claimsPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Ownership claims to review\")");
	private By users = AppiumBy.androidUIAutomator("new UiSelector().text(\" Users \")");
	private By userPage = AppiumBy.xpath("//android.widget.TextView[starts-with(@text,'Platform members')]");
	private By suspend = AppiumBy.androidUIAutomator("new UiSelector().text(\" Suspend \").instance(0)");
	private By suspendToastMsg = AppiumBy.androidUIAutomator("new UiSelector().text(\"SUSPENDED\").instance(0)");
	private By restore = AppiumBy.androidUIAutomator("new UiSelector().text(\" Restore \").instance(0)");
	private By restoreMsg = AppiumBy.androidUIAutomator("new UiSelector().text(\" Suspend \").instance(0)");
	private By categories = AppiumBy.androidUIAutomator("new UiSelector().text(\" Categories \")");
	private By categoryHeader = AppiumBy.xpath("//android.widget.TextView[starts-with(@text,'Categories (')]");
	private By newButton = AppiumBy.androidUIAutomator("new UiSelector().text(\" New \")");
	private By categoryName = AppiumBy.androidUIAutomator("new UiSelector().text(\"e.g. Restaurants\")");
	private By addCategory = AppiumBy.androidUIAutomator("new UiSelector().text(\" Add category \")");
	private By business = AppiumBy.androidUIAutomator("new UiSelector().text(\" Businessess \")");
	private By businesses = AppiumBy.androidUIAutomator("new UiSelector().text(\"Businesses\")");
	private By verify = AppiumBy.androidUIAutomator("new UiSelector().text(\" Verify \").instance(0)");
	private By verified = AppiumBy.androidUIAutomator("new UiSelector().text(\" Verified \")");
	private By feature = AppiumBy.androidUIAutomator("new UiSelector().text(\" Feature \").instance(0)");
	private By featured = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"toastText2\")");
	private By delete = AppiumBy.androidUIAutomator("new UiSelector().text(\"󰩺\").instance(0)");

	private By claimsReview = AppiumBy.androidUIAutomator("new UiSelector().text(\"Claim reviews\")");
	private By manageUsers = AppiumBy.androidUIAutomator("new UiSelector().text(\"Manage users\")");
	private By manageCategories = AppiumBy.androidUIAutomator("new UiSelector().text(\"Manage categories\")");
	private By Business = AppiumBy.androidUIAutomator("new UiSelector().text(\"Businesses\")");
	private By Notifications = AppiumBy.androidUIAutomator("new UiSelector().text(\"Notifications\")");
	private By NotificationScreen = AppiumBy.androidUIAutomator("new UiSelector().text(\"ACTIVITY\")");

	public ProfilePage(AppiumDriver driver) {
		this.utils = new ElementUtilis(driver);

	}

	public void clicksignIn() {
		utils.click(signin);
	}

	public void enterUsername(String string) {
		utils.sendKeys(Username, string);
	}

	public void enterPassword(String string) {
		utils.sendKeys(Password, string);
	}

	public void clickLogin() {
		utils.click(LoginBtn);
	}

	public void clickProfile() {
		utils.click(profile);
	}

	public boolean verifyControlcenter() {
		return utils.isDisplayed(adminControlCenter);

	}

	public void clickModeration() {

		utils.click(BusiessModeration);
	}

	public void verifykApproval() {
		utils.isDisplayed(approval);
	}

	public void clickClaims() {
		utils.click(claims);
	}

	public boolean verifyClaim() {
		return utils.isDisplayed(claimsPage);

	}

	public void clickUser() {
		utils.click(users);

	}

	public boolean verifyUsers() {
		return utils.isDisplayed(userPage);

	}

	public void clickSuspend() {
		utils.click(suspend);
	}

	public boolean suspended() {
		return utils.isDisplayed(suspendToastMsg);

	}

	public void clickRestore() {
		utils.click(restore);

	}

	public boolean suspend() {
		return utils.isDisplayed(restoreMsg);
	}

	public void clickCategory() {
		utils.click(categories);

	}

	public boolean categoryHeader() {
		return utils.isDisplayed(categoryHeader);

	}

	public String gettext() {
		return utils.getText(categoryHeader);
	}

	public void clickNew() {
		utils.click(newButton);

	}

	public void EnterCategory(String string) {
		utils.sendKeys(categoryName, string);

	}

	public void clickAddCategories() {
		utils.click(addCategory);

	}

	public void clickBusiness() {
		utils.click(business);

	}

	public boolean verifyBusinessPage() {
		return utils.isDisplayed(businesses);

	}

	public void clickVerifycard() {
		utils.click(verify);

	}

	public boolean observeVerify() {
		return utils.isDisplayed(verified);

	}

	public void clickfeature() {
		utils.click(feature);

	}

	public boolean observefeature() {
		return utils.isDisplayed(featured);

	}

	public void clickdelete() {
		utils.click(delete);

	}

	public void claimsreview() {
		utils.click(claimsReview);

	}

	public void manageUser() {
		utils.click(manageUsers);

	}

	public void managecategory() {
		utils.click(manageCategories);

	}

	public void businessIcon() {
		utils.click(Business);

	}

	public void notification() {
		utils.click(Notifications);

	}

	public boolean notificationScreen() {
		return utils.isDisplayed(NotificationScreen);

	}

	public void navigateBack() {
		utils.navigateBack();
	}

}
