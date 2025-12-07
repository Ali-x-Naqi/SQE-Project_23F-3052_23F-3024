/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.ResizablePage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ResizableSteps {
    
    ResizablePage resizablePage;
    int initialWidth;

    @When("user navigates to Interactions -> Resizable")
    public void user_navigates_to_resizable() throws InterruptedException {
        resizablePage = new ResizablePage(BaseClass.driver);
        Thread.sleep(1000);
        resizablePage.navigateToResizablePage();
    }

    @When("user checks the initial size of the box")
    public void check_initial_size() throws InterruptedException {
        Thread.sleep(1000);
        initialWidth = resizablePage.getBoxWidth();
        System.out.println(">> Initial Width: " + initialWidth);
    }

    @When("user drags the resize handle to increase size")
    public void user_resizes_box_larger() throws InterruptedException {
        Thread.sleep(1000);
        // Expand: Move Right (+200) and Down (+100)
        resizablePage.resizeBox(200, 100);
        Thread.sleep(2000);
    }

    @Then("the box should be larger than before")
    public void verify_larger() {
        int currentWidth = resizablePage.getBoxWidth();
        System.out.println(">> Expanded Width: " + currentWidth);
        Assert.assertTrue(currentWidth > initialWidth, "Box did not expand!");
    }

    @When("user drags the resize handle to restore original size")
    public void user_resizes_box_smaller() throws InterruptedException {
        Thread.sleep(1000);
        // Shrink: Move Left (-200) and Up (-100)
        resizablePage.resizeBox(-200, -100);
        Thread.sleep(2000); 
    }

    @Then("the box should be back to original size")
    public void verify_original_size() {
        int currentWidth = resizablePage.getBoxWidth();
        System.out.println(">> Restored Width: " + currentWidth);
        
        int difference = Math.abs(currentWidth - initialWidth);
        System.out.println(">> Difference: " + difference);

        // Tolerance set to 50px to handle browser drag variations
        Assert.assertTrue(difference < 50, 
            "Box did not return close enough to original size! Diff: " + difference + "px");
    }

    // --- THIS WAS MISSING ---
    @Then("resizable test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Resizable_Test", "Passed_" + System.currentTimeMillis());
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_Resizable_Test"));
    }
}

