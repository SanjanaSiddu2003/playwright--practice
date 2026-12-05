package com.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeEach
    void setUp() {
        // Start a visible browser and open a fresh TodoMVC page for each test.
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://demo.playwright.dev/todomvc");
    }

    @AfterEach
    void closeBrowser() {
        // Close Chromium and its Playwright owner after every test.
        try {
            if (browser != null) {
                browser.close();
            }
        } finally {
            if (playwright != null) {
                playwright.close();
            }
        }
    }

    protected void addTask(String task) {
        Locator newTodo = page.getByPlaceholder("What needs to be done?");
        newTodo.fill(task);
        newTodo.press("Enter");
    }

    protected Locator todoNamed(String task) {
        return page.getByRole(AriaRole.LISTITEM)
                .filter(new Locator.FilterOptions().setHasText(task));
    }
}
