/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.SelectablePage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SelectableSteps {
    
    SelectablePage selectablePage;

    @When("user navigates to Interactions -> Selectable")
    public void user_navigates_to_selectable() throws InterruptedException {
        selectablePage = new SelectablePage(BaseClass.driver);
        Thread.sleep(1000);
        selectablePage.navigateToSelectablePage();
    }

    @When("user clicks on the Serialize tab")
    public void user_clicks_serialize_tab() throws InterruptedException {
        Thread.sleep(1000);
        selectablePage.clickSerializeTab();
    }

    @When("user selects the item {string}")
    public void user_selects_item(String itemName) throws InterruptedException {
        Thread.sleep(1000); // Visual wait
        selectablePage.selectItemByName(itemName);
    }

    @Then("the result message should be {string}")
    public void verify_result_message(String expectedMsg) throws InterruptedException {
        Thread.sleep(500); // Wait for text to update
        String actualMsg = selectablePage.getResultText();
        
        // Use Assert.assertTrue to check if the message contains the expected text
        Assert.assertTrue(actualMsg.contains(expectedMsg), 
            "Expected: " + expectedMsg + " but found: " + actualMsg);
            
        System.out.println(">> Verified selection: " + actualMsg);
    }

    @Then("selectable test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Selectable_Test", "Passed_" + System.currentTimeMillis());
    }
}

