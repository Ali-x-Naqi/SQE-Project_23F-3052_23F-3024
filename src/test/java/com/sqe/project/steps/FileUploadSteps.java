/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.FileUploadPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class FileUploadSteps {
    
    FileUploadPage uploadPage;

    @When("user navigates to More -> File Upload")
    public void user_navigates_to_file_upload() throws InterruptedException {
        uploadPage = new FileUploadPage(BaseClass.driver);
        Thread.sleep(1000);
        uploadPage.navigateToFileUploadPage();
    }

    @When("user uploads the file {string}")
    public void user_uploads_file(String fileName) throws InterruptedException {
        Thread.sleep(1500); // Wait for page to settle
        
        System.out.println(">> Browsing for file...");
        uploadPage.browseFile(fileName);
        
        // VISUAL WAIT: Pause so you see the file path in the box
        Thread.sleep(2000); 
        
        System.out.println(">> Clicking Upload Button...");
        uploadPage.clickUploadButton();
        
        // VISUAL WAIT: Pause so you see the upload animation/result
        Thread.sleep(2000); 
    }

    @Then("the file should be successfully uploaded")
    public void verify_upload() {
        boolean success = uploadPage.isFileUploaded();
        System.out.println(">> 'Remove' button visible? " + success);
        Assert.assertTrue(success, "File was not selected/uploaded correctly!");
    }

    @Then("upload test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_FileUpload_Test", "Passed_" + System.currentTimeMillis());
    }
}

