package com.example;

import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class DeleteTaskTest extends BaseTest {
    @Test
    void deletesTask() {
        // Add a task to remove.
        addTask("Read");
        var readTask = todoNamed("Read");

        // Reveal and click the task's delete button.
        readTask.hover();
        readTask.getByRole(AriaRole.BUTTON).click();

        // Confirm the task no longer appears in the list.
        assertFalse(readTask.isVisible(), "Expected Read to be deleted");
    }
}
