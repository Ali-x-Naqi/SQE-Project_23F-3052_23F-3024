/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.VideoPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class VideoSteps {
    
    VideoPage videoPage;
    String parentWindowID;

    @When("user navigates to Video -> Youtube")
    public void user_navigates_to_video() throws InterruptedException {
        videoPage = new VideoPage(BaseClass.driver);
        Thread.sleep(1000);
        videoPage.navigateToYoutubeVideo();
    }

    @When("user plays the video")
    public void user_plays_video() throws InterruptedException {
        Thread.sleep(2000); // Wait for iframe to load
        videoPage.playVideo();
        System.out.println(">> Video Started.");
        
        // Let it play for 5 seconds so you can see it
        Thread.sleep(5000); 
    }

    @When("user clicks on Watch on YouTube button")
    public void user_clicks_youtube_link() throws InterruptedException {
        videoPage.clickWatchOnYouTube();
        Thread.sleep(2000); // Wait for new tab to open
    }

    @Then("user should see a new tab opening YouTube")
    public void verify_youtube_tab() {
        // Switch to the new tab
        parentWindowID = videoPage.switchToNewTab();
        
        String newUrl = videoPage.getCurrentUrl();
        System.out.println(">> New Tab URL: " + newUrl);
        
        Assert.assertTrue(newUrl.contains("youtube.com"), 
            "Did not navigate to YouTube tab! URL: " + newUrl);
    }

    @Then("user closes the new tab and returns to video page")
    public void return_to_video() throws InterruptedException {
        Thread.sleep(2000);
        videoPage.closeTabAndReturn(parentWindowID);
        System.out.println(">> Returned to main video page.");
    }

    @Then("video test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Video_Test", "Passed_" + System.currentTimeMillis());
    }
}

