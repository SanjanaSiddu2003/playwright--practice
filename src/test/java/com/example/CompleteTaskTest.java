package com.example;

import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CompleteTaskTest extends BaseTest {
    @Test
    void completesTask() {
        // Add a task that can be marked complete.
        addTask("Read");
        var readTask = todoNamed("Read");

        // Toggle the task's completion checkbox.
        readTask.getByRole(AriaRole.CHECKBOX).click();

        // Confirm the task is completed.
        assertTrue(
                readTask.getByRole(AriaRole.CHECKBOX).isChecked(),
                "Expected Read to be marked completed");
    }
}
