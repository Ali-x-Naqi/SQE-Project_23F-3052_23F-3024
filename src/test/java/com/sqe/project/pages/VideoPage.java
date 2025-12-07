/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.Set;

public class VideoPage {
    WebDriver driver;

    // --- Menu Locators ---
    By videoMenu   = By.xpath("//a[contains(text(),'Video')]");
    By youtubeLink = By.xpath("//a[contains(text(),'Youtube')]");

    // --- Video Player Locators ---
    // The Iframe containing the player
    By videoIframe = By.tagName("iframe");
    
    // The big "Play" button in the center (YouTube specific class)
    By playButton = By.cssSelector("button.ytp-large-play-button");
    
    // The "Watch on YouTube" link (bottom left of player)
    By watchOnYoutubeBtn = By.cssSelector("a.ytp-youtube-button");

    public VideoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToYoutubeVideo() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(videoMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(youtubeLink).click();
    }

    public void playVideo() {
        // 1. Switch to the Iframe
        try {
            WebElement iframe = driver.findElement(videoIframe);
            driver.switchTo().frame(iframe);
        } catch (Exception e) {
            System.out.println(">> Could not switch to iframe, maybe already there?");
        }
        
        // 2. Click Play
        try {
            WebElement btn = driver.findElement(playButton);
            btn.click();
        } catch (Exception e) {
            // If large play button not found, try the bottom bar play button or generic click
            try {
                driver.findElement(By.cssSelector(".ytp-play-button")).click();
            } catch (Exception ex) {
                System.out.println(">> Play button not found, assuming auto-play or already playing.");
            }
        }
    }

    public void clickWatchOnYouTube() {
        // We are already inside the iframe from the previous step
        try {
            driver.findElement(watchOnYoutubeBtn).click();
        } catch (Exception e) {
            System.out.println(">> Failed to click Watch on YouTube button.");
        }
        
        // Switch back to default content immediately so we can handle windows
        driver.switchTo().defaultContent();
    }

    public String switchToNewTab() {
        String mainWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        return mainWindow; // Return the ID of the original tab
    }

    public void closeTabAndReturn(String parentWindow) {
        driver.close();
        driver.switchTo().window(parentWindow);
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
