package com.example;

import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EditTaskTest extends BaseTest {
    @Test
    void editsTask() {
        // Add a task, then open it for editing.
        addTask("Read");
        todoNamed("Read").getByText("Read").dblclick();

        // Save the task with its updated name.
        var editField = todoNamed("Read").locator("input.edit");
        editField.fill("Read a book");
        editField.press("Enter");

        // Confirm the new name is shown and the old name is gone.
        assertTrue(todoNamed("Read a book").isVisible(), "Expected the edited task to appear");
        assertFalse(
                page.getByText("Read", new Page.GetByTextOptions().setExact(true)).isVisible(),
                "Expected the old task name to be gone");
    }
}
