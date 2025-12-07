/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SliderPage {
    WebDriver driver;

    // --- Locators ---
    By widgetsMenu = By.xpath("//a[contains(text(),'Widgets')]");
    By sliderLink  = By.xpath("//a[contains(text(),'Slider')]");
    
    // The handle you drag
    By sliderHandle = By.xpath("//a[contains(@class, 'ui-slider-handle')]");
    
    // The blue bar that fills up (used to verify width)
    By sliderBar = By.id("slider");

    public SliderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToSliderPage() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(widgetsMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(sliderLink).click();
    }

    public void moveSlider(int xOffset) {
        WebElement handle = driver.findElement(sliderHandle);
        Actions action = new Actions(driver);
        
        // Click handle -> Drag Right -> Release
        action.clickAndHold(handle)
              .moveByOffset(xOffset, 0) // 0 for Y-axis because we only move horizontally
              .release()
              .build()
              .perform();
    }

    public String getSliderStyle() {
        // We check the 'style' attribute of the handle (e.g., "left: 50%;")
        return driver.findElement(sliderHandle).getAttribute("style");
    }
}

