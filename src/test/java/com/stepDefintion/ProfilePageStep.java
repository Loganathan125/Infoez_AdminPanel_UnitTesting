package com.stepDefintion;

import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.ProfilePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfilePageStep {
	ProfilePage page = new ProfilePage(DriverManager.getDriver());


	@When("the user tap profile button")
	public void the_user_tap_profile_button() {
		page.clickProfile();
	}

	@Then("the admin control center is displayed on profile")
	public void the_admin_control_center_is_displayed_on_profile() {
		page.verifyControlcenter();
		Assert.assertTrue(page.verifyControlcenter(), "Admin ControlCenter Page is Not displayed");
	}

	@Given("the user tap on business moderation menu")
	public void the_user_tap_on_business_moderation_menu() {
		page.clickModeration();

	}

	@When("the approvals page is displayed")
	public void the_approvals_page_is_displayed() {
		page.verifykApproval();
	}

	@When("the user tap on claims card")
	public void the_user_tap_on_claims_card() {
		page.clickClaims();
	}

	@Then("the user should be verify the claims card")
	public void the_user_should_be_verify_the_claims_card() {
		page.verifyClaim();
		Assert.assertTrue(page.verifyClaim(), "Claims Page is Not displayed");
	}

	@Then("the user tap on users card")
	public void the_user_tap_on_users_card() {
		page.clickProfile();
		page.clickModeration();
		page.clickUser();
	}

	@Then("the user should be verify the users card")
	public void the_user_should_be_verify_the_users_card() {

		Assert.assertTrue(page.verifyUsers(), "Users Page is Not displayed");
	}

	@Then("the user tap on suspend button")
	public void the_user_tap_on_suspend_button() {
		page.clickSuspend();
	}

	@Then("the user should be verify toast message")
	public void the_user_should_be_verify_toast_message() {
		Assert.assertTrue(page.suspended(), "Suspended card is not displayed");
	}

	@Then("the user tap on restore button")
	public void the_user_tap_on_restore_button() {
		page.clickRestore();
	}

	@Then("the user should be verify the restore toast message")
	public void the_user_should_be_verify_the_restore_toast_message() {
		Assert.assertTrue(page.suspend(), "Restore card is not displayed");
	}

	@Then("the user tap on category card")
	public void the_user_tap_on_category_card() {
		
		page.clickCategory();
	}

	@Then("the user should be verify the category card")
	public void the_user_should_be_verify_the_category_card() {

		page.gettext();
		System.out.println("BeforeCategoryCount " + page.gettext());
		Assert.assertTrue(page.categoryHeader(), "Category Page is Not displayed");
	}

	@When("the user tap on add new button")
	public void the_user_tap_on_add_new_button() {
		page.clickProfile();
		page.clickModeration();
		page.clickCategory();
		page.clickNew();
	}

	@When("the user enter new category name {string}")
	public void the_user_enter_new_category_name(String string) {
		page.EnterCategory(string);
	}

	@Then("the user tab on add category button")
	public void the_user_tab_on_add_category_button() {
		page.clickAddCategories();
	}

	@Then("the user should be verify the new category name")
	public void the_user_should_be_verify_the_new_category_name() {
		page.gettext();
		System.out.println("AfterCategoryCount " + page.gettext());
	}

	@Then("the usser tap on Business card")
	public void the_usser_tap_on_business_card() {
		page.clickBusiness();
	}

	@Then("the user should be verify the business card")
	public void the_user_should_be_verify_the_business_card() {

		Assert.assertTrue(page.verifyBusinessPage(), "The Busines Page is Not Displayed");
	}

	@Then("the user tap on verified card")
	public void the_user_tap_on_verified_card() {
		page.clickVerifycard();
	}

	@Then("the user tap on feature card")
	public void the_user_tap_on_feature_card() {
		page.clickfeature();
	}

	@Then("the user tap on delete button")
	public void the_user_tap_on_delete_button() {
		page.clickdelete();
		page.navigateBack();

	}

	@When("the user tap on Claims reviews menu")
	public void the_user_tap_on_claims_reviews_menu() {
		page.clickProfile();
		page.claimsreview();
	}

	@When("the user should be verify the cliams page")
	public void the_user_should_be_verify_the_cliams_page() {
		Assert.assertTrue(page.verifyClaim(), "Claims Page is Not displayed");
		page.navigateBack();

	}

	@When("the user tap on users menu")
	public void the_user_tap_on_users_menu() {
		page.manageUser();
	}

	@Then("the user should be verify the Manage users menu")
	public void the_user_should_be_verify_the_manage_users_menu() {
		Assert.assertTrue(page.verifyUsers(), "Users Page is Not displayed");
		page.navigateBack();
	}

	@Then("the user tap on manage category menu")
	public void the_user_tap_on_manage_category_menu() {
		page.managecategory();
	}

	@Then("the users should be verify the Manage Categories menu")
	public void the_users_should_be_verify_the_manage_categories_menu() {
		Assert.assertTrue(page.categoryHeader(), "Category Page is Not displayed");
		page.navigateBack();
	}

	@Then("the user tap on business menu")
	public void the_user_tap_on_business_menu() {
		page.businessIcon();
	}

	@Then("the user should be verifyb the business menu")
	public void the_user_should_be_verifyb_the_business_menu() {
		Assert.assertTrue(page.verifyBusinessPage(), "The Busines Page is Not Displayed");
		page.navigateBack();
	}

	@Then("the user tap on Notification")
	public void the_user_tap_on_notification() {
		page.notification();
	}

	@Then("the user should be verify the notification screen")
	public void the_user_should_be_verify_the_notification_screen() {
		Assert.assertTrue(page.notificationScreen(), "The Notification Screen is Not Displayed");
		page.navigateBack();
	}

}
