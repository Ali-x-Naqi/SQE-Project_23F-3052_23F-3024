/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.UIValidationPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class UIValidationSteps {
    
    UIValidationPage uiPage;

    // Note: We reuse "user navigates to" from DemoRegisterSteps.
    // So we just initialize our page object lazily or in the first unique step.

    @Then("the page title should be {string}")
    public void verify_title(String expectedTitle) throws InterruptedException {
        uiPage = new UIValidationPage(BaseClass.driver);
        Thread.sleep(1000); // Visual wait
        
        String actualTitle = uiPage.getPageTitle();
        System.out.println(">> Actual Title: " + actualTitle);
        
        Assert.assertEquals(actualTitle, expectedTitle, "Page Title mismatch!");
    }

    @Then("the page URL should contain {string}")
    public void verify_url(String partialUrl) {
        String actualUrl = uiPage.getCurrentUrl();
        System.out.println(">> Actual URL: " + actualUrl);
        
        Assert.assertTrue(actualUrl.contains(partialUrl), 
            "URL did not contain expected text! Found: " + actualUrl);
    }

    @Then("ui validation test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_UIValidation_Test", "Passed_" + System.currentTimeMillis());
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_UIValidation_Test"));
    }
}

