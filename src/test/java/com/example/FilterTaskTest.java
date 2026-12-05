package com.example;

import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FilterTaskTest extends BaseTest {
    @Test
    void filtersCompletedTasks() {
        // Add one task to complete and one to leave active.
        addTask("Read");
        addTask("Write");

        // Complete Read, then show only completed tasks.
        todoNamed("Read").getByRole(AriaRole.CHECKBOX).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Completed")).click();

        // Confirm the completed task is shown and the active task is filtered out.
        assertTrue(todoNamed("Read").isVisible(), "Expected Read in the completed filter");
        assertFalse(todoNamed("Write").isVisible(), "Expected Write to be hidden by the completed filter");
    }
}
