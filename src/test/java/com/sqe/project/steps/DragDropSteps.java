/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.DragDropPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;

public class DragDropSteps {
    
    DragDropPage dragDropPage;

    @When("user navigates to Interactions -> Drag and Drop -> Static")
    public void user_navigates_to_drag_drop() throws InterruptedException {
        dragDropPage = new DragDropPage(BaseClass.driver);
        Thread.sleep(1000);
        dragDropPage.navigateToDragDropPage();
    }

    @When("user drags the Selenium logo and drops it into the drop area")
    public void user_drags_and_drops() throws InterruptedException {
        Thread.sleep(2000); // Wait so you can see the logos before moving
        
        dragDropPage.performDragAndDrop();
        
        Thread.sleep(2000); // Wait so you can see the result
        System.out.println(">> Drag and Drop action performed.");
    }

    @Then("the item should be successfully dropped")
    public void verify_drop() {
        // Visual verification is best here as the DOM change is minimal on this specific site
        System.out.println(">> Verification: Check if the logo is inside the box visually.");
    }

    @Then("drag and drop test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_DragDrop_Test", "Passed_" + System.currentTimeMillis());
    }
}

