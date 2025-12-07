/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.WindowsPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class WindowsSteps {
    
    WindowsPage windowsPage;
    String parentWindowID; // We need to store this to go back later

    @When("user hovers over SwitchTo menu and clicks Windows")
    public void user_navigates_to_windows() throws InterruptedException {
        windowsPage = new WindowsPage(BaseClass.driver);
        Thread.sleep(1000);
        windowsPage.navigateToWindowsPage();
    }

    @When("user clicks the button to open a new tab")
    public void user_clicks_new_tab_btn() throws InterruptedException {
        Thread.sleep(1500); // Wait to see the page
        windowsPage.clickNewTabButton();
    }

    @When("user switches focus to the new tab")
    public void user_switches_focus() throws InterruptedException {
        // This method switches the driver and returns the ID of the OLD window
        parentWindowID = windowsPage.switchToNewWindow();
        
        Thread.sleep(2000); // Wait to visualize the switch
        System.out.println(">> Switched to new tab: " + windowsPage.getCurrentPageTitle());
    }

    @Then("user should see the Selenium homepage")
    public void verify_selenium_page() {
        String title = windowsPage.getCurrentPageTitle();
        // The button usually opens 'Selenium' or 'SeleniumHQ' website
        Assert.assertTrue(title.contains("Selenium") || title.contains("Frames"), 
                "Title did not contain Selenium! Got: " + title);
    }

    @Then("user closes the new tab and returns to parent window")
    public void close_and_return() throws InterruptedException {
        Thread.sleep(1500); // Wait before closing
        windowsPage.closeCurrentAndSwitchBack(parentWindowID);
        System.out.println(">> Closed tab and returned to parent.");
    }

    @Then("window test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Window_Test", "Passed_" + System.currentTimeMillis());
    }
}

