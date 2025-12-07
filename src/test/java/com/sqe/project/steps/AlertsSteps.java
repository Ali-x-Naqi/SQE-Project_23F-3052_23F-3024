/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.AlertsPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class AlertsSteps {
    
    AlertsPage alertsPage;

    // We reuse the navigation step from DemoRegisterSteps automatically.
    // However, we need to initialize our Page Object here.
    @When("user hovers over SwitchTo menu and clicks Alerts")
    public void user_navigates_menu() throws InterruptedException {
        alertsPage = new AlertsPage(BaseClass.driver);
        
        // Visual Wait
        Thread.sleep(2000); 
        
        alertsPage.navigateToAlertsPage();
    }

    @When("user clicks the button to display an alert box")
    public void user_clicks_alert_button() throws InterruptedException {
        // Visual Wait
        Thread.sleep(2000);
        
        alertsPage.clickAlertWithOkCancelTab();
        
        // Visual Wait before clicking the button that triggers popup
        Thread.sleep(2000);
        
        alertsPage.clickConfirmButton();
    }

    @When("user switches to alert and accepts it")
    public void user_accepts_alert() throws InterruptedException {
        // Visual Wait: Wait 2 seconds so you can SEE the popup box before we close it
        Thread.sleep(2000);
        
        alertsPage.acceptAlert();
    }

    @Then("user should see the message {string}")
    public void verify_message(String expectedMsg) throws InterruptedException {
        Thread.sleep(1000); // Wait for text to update
        String actualMsg = alertsPage.getResultText();
        Assert.assertTrue(actualMsg.contains(expectedMsg), "Alert message did not match!");
    }

    @Then("alert test result is logged in Redis")
    public void log_alert_redis() {
        RedisUtil.saveData("Last_Alert_Test", "Passed_" + System.currentTimeMillis());
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_Alert_Test"));
    }
}

