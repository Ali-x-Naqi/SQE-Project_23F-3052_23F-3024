/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BrokenImagePage {
    WebDriver driver;

    public BrokenImagePage(WebDriver driver) {
        this.driver = driver;
    }

    public int getBrokenImageCount() {
        // 1. Find all image tags on the page
        List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println(">> Total images found: " + images.size());
        
        int brokenCount = 0;

        for (WebElement img : images) {
            String src = img.getAttribute("src");

            // Skip empty sources
            if (src == null || src.isEmpty()) {
                System.out.println(">> Skipped image with empty source.");
                continue;
            }

            // 2. Verify the URL status
            try {
                int responseCode = getResponseCode(src);
                
                if (responseCode >= 400) {
                    System.err.println("!! BROKEN IMAGE: " + src + " (Status: " + responseCode + ")");
                    brokenCount++;
                } else {
                    System.out.println(">> Valid Image: " + src + " (Status: " + responseCode + ")");
                }
            } catch (Exception e) {
                System.err.println("!! ERROR Checking: " + src);
                brokenCount++;
            }
        }
        return brokenCount;
    }

    // Helper method to ping the URL
    private int getResponseCode(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("HEAD"); // We only need headers, not the whole image
        connection.connect();
        return connection.getResponseCode();
    }
}

