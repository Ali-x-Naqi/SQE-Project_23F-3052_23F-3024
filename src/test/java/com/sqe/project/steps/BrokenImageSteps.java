/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.BrokenImagePage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class BrokenImageSteps {
    
    BrokenImagePage imagePage;
    int brokenCount = 0;

    @When("user scans all images on the page")
    public void user_scans_images() throws InterruptedException {
        imagePage = new BrokenImagePage(BaseClass.driver);
        Thread.sleep(2000); // Visual Wait
        
        System.out.println(">> Starting Image Scan...");
        brokenCount = imagePage.getBrokenImageCount();
        System.out.println(">> Scan Complete. Broken Images: " + brokenCount);
    }

    @Then("there should be no broken images found")
    public void verify_no_broken_images() {
        // If count > 0, the test fails
        Assert.assertEquals(brokenCount, 0, "Found " + brokenCount + " broken images on the page!");
    }

    @Then("broken image test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_BrokenImage_Test", "Passed_Count_" + brokenCount);
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_BrokenImage_Test"));
    }
}

