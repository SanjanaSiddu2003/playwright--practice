package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AddTaskTest extends BaseTest {
    @Test
    void addsTask() {
        // Add a new task to the list.
        addTask("Read");

        // Confirm the task appears on the page.
        assertTrue(todoNamed("Read").isVisible(), "Expected Read to appear in the task list");
    }
}
