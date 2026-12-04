package com.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoMvcTest {
    @Test
    void addsAndShowsBothTasks() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));
            try {
                Page page = browser.newPage();
                page.navigate("https://demo.playwright.dev/todomvc");

                var newTodo = page.getByPlaceholder("What needs to be done?");
                newTodo.fill("Study");
                newTodo.press("Enter");
                newTodo.fill("Walk");
                newTodo.press("Enter");

                List<String> visibleTodos = page.locator(".todo-list li label").allTextContents();
                assertTrue(
                        visibleTodos.containsAll(List.of("Study", "Walk")),
                        "Expected Study and Walk to be shown, but found: " + visibleTodos);
            } finally {
                browser.close();
            }
        }
    }
}
