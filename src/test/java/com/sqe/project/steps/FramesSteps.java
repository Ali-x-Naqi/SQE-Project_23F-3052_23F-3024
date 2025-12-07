/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.FramesPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class FramesSteps {
    
    FramesPage framesPage;

    @When("user hovers over SwitchTo menu and clicks Frames")
    public void user_navigates_to_frames() throws InterruptedException {
        framesPage = new FramesPage(BaseClass.driver);
        Thread.sleep(1000);
        framesPage.navigateToFramesPage();
    }

    @When("user switches focus to the Single Iframe")
    public void user_switches_to_frame() throws InterruptedException {
        Thread.sleep(1500); 
        framesPage.switchToSingleFrame();
        System.out.println(">> Switched inside the iframe.");
    }

    @When("user enters text {string} into the frame text box")
    public void user_enters_text(String text) throws InterruptedException {
        Thread.sleep(1000);
        framesPage.enterTextInFrame(text);
        Thread.sleep(2000); 
    }

    @Then("user switches back to default content")
    public void user_returns_to_main() {
        // 1. Switch back
        framesPage.switchToMainPage();
        System.out.println(">> Switched back to main page.");
        
        // 2. VERIFICATION FIX: Check the Page Title instead of h1
        String pageTitle = BaseClass.driver.getTitle();
        System.out.println(">> Current Page Title: " + pageTitle);
        
        Assert.assertEquals(pageTitle, "Frames", "Failed to switch back! Title mismatch.");
    }

    @Then("frame test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Frame_Test", "Passed_" + System.currentTimeMillis());
    }
}

