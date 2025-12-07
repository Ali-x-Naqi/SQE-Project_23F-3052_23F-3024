/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.ContactUsPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.ExcelUtil;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.io.IOException;
import java.util.Map;

public class ContactUsSteps {
    
    ContactUsPage contactPage;
    Map<String, String> data;

    @When("user clicks on Contact Us button")
    public void user_clicks_contact_us() throws InterruptedException {
        contactPage = new ContactUsPage(BaseClass.driver);
        Thread.sleep(1000);
        contactPage.clickContactUsMenu();
    }

    @When("user fills contact form with data from Excel row {int}")
    public void user_fills_contact_form(Integer rowNum) throws IOException, InterruptedException {
        Thread.sleep(1000);
        
        // 1. Read the SAME row used for registration
        data = ExcelUtil.getTestData("AutomationData.xlsx", "LoginData", rowNum - 1);
        
        // 2. Reuse existing columns + the new ones
        String name    = data.get("firstName"); // Reusing "First Name"
        String email   = data.get("email");     // Reusing "Email"
        String subject = data.get("subject");   // New
        String message = data.get("message");   // New
        
        System.out.println(">> Filling Contact Form as: " + name);
        
        // 3. Fill the form
        contactPage.fillForm(name, email, subject, message);
    }

    @When("user clicks Submit button")
    public void user_clicks_submit() throws InterruptedException {
        Thread.sleep(1000);
        contactPage.clickSubmit();
    }

    @When("user accepts the OK alert")
    public void user_accepts_alert() throws InterruptedException {
        Thread.sleep(1000); 
        contactPage.handleAlert();
        Thread.sleep(2000); 
    }

    @Then("user should see the success message {string}")
    public void verify_success(String expectedMsg) {
        String actualMsg = contactPage.getSuccessMessage();
        Assert.assertEquals(actualMsg, expectedMsg, "Success message mismatch!");
    }

    @When("user clicks the Home button")
    public void user_clicks_home() throws InterruptedException {
        Thread.sleep(1000);
        contactPage.clickHomeButton();
    }

    @Then("user should be back on the Home page")
    public void verify_home_page() throws InterruptedException {
        Thread.sleep(1000);
        String currentUrl = BaseClass.driver.getCurrentUrl();
        // The URL typically reverts to the base domain
        Assert.assertTrue(currentUrl.equals("https://automationexercise.com/"), 
            "Did not return to Home! Current URL: " + currentUrl);
    }

    @Then("contact form test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_ContactUs_Test", "Submitted_" + System.currentTimeMillis());
    }
}

