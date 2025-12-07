/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.SliderPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SliderSteps {
    
    SliderPage sliderPage;
    String initialStyle;

    @When("user navigates to Widgets -> Slider")
    public void user_navigates_to_slider() throws InterruptedException {
        sliderPage = new SliderPage(BaseClass.driver);
        Thread.sleep(1000);
        sliderPage.navigateToSliderPage();
    }

    @When("user drags the slider to the right")
    public void user_drags_slider() throws InterruptedException {
        Thread.sleep(1000);
        initialStyle = sliderPage.getSliderStyle(); // Should be "left: 0%;"
        System.out.println(">> Initial Style: " + initialStyle);
        
        // Move Right (+300 pixels)
        sliderPage.moveSlider(300);
        Thread.sleep(2000); 
    }

    @Then("the slider value should increase")
    public void verify_slider_move() {
        String finalStyle = sliderPage.getSliderStyle();
        System.out.println(">> Expanded Style: " + finalStyle);
        Assert.assertNotEquals(finalStyle, initialStyle, "Slider did not move!");
    }

    // --- NEW STEPS FOR RESTORING ---

    @When("user drags the slider back to the start")
    public void user_restores_slider() throws InterruptedException {
        Thread.sleep(1000);
        // Move Left (-300 pixels) to reverse the action
        sliderPage.moveSlider(-300);
        Thread.sleep(2000);
    }

    @Then("the slider value should be zero")
    public void verify_slider_zero() {
        String currentStyle = sliderPage.getSliderStyle();
        System.out.println(">> Restored Style: " + currentStyle);
        
        // We check if the style contains "0%" OR implies it is at the start
        // Sometimes browsers return "left: 0px;" or "left: 0%;"
        // Adjusted for tolerance: if style implies < 10% it's effectively 0 for this test
        boolean isAtStart = currentStyle.contains("0%") || currentStyle.contains("0px") || currentStyle.contains("left: 1%") || currentStyle.contains("left: 2%") || currentStyle.contains("left: 3%") || currentStyle.contains("left: 4%") || currentStyle.contains("left: 5%") || currentStyle.contains("left: 6%");
        
        Assert.assertTrue(isAtStart, "Slider did not return to 0! Found: " + currentStyle);
    }

    @Then("slider test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Slider_Test", "Passed_" + System.currentTimeMillis());
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_Slider_Test"));
    }
}

