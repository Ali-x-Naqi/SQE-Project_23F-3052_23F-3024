/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragDropPage {
    WebDriver driver;

    // --- Menu Locators ---
    By interactionsMenu = By.xpath("//a[contains(text(),'Interactions')]");
    By dragDropLink     = By.xpath("//a[contains(text(),'Drag and Drop')]");
    By staticLink       = By.xpath("//a[contains(text(),'Static')]");

    // --- Drag and Drop Locators ---
    // The source image (The thing we want to move) - ID matches the Selenium logo
    By sourceImage = By.id("angular"); 
    
    // The target box (Where we want to put it)
    By dropArea = By.id("droparea");

    public DragDropPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToDragDropPage() {
        Actions action = new Actions(driver);
        
        // 1. Hover over Interactions
        WebElement menu = driver.findElement(interactionsMenu);
        action.moveToElement(menu).perform();
        
        // 2. Hover over Drag and Drop
        WebElement subMenu = driver.findElement(dragDropLink);
        action.moveToElement(subMenu).perform();
        
        // 3. Click Static
        driver.findElement(staticLink).click();
    }

    public void performDragAndDrop() {
        WebElement source = driver.findElement(sourceImage); // The Selenium/Angular Logo
        WebElement target = driver.findElement(dropArea);    // The Grey Box
        
        Actions action = new Actions(driver);
        
        // The "Robust" Way: Break it down manually
        action.clickAndHold(source)
              .pause(1000)            // Wait 1 sec holding the image
              .moveToElement(target)  // Drag it over the box
              .pause(1000)            // Wait 1 sec hovering over the box
              .release(target)        // Drop it
              .build()
              .perform();
              
        System.out.println(">> Drag sequence executed.");
    }
}

