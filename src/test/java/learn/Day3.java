package learn;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day3 {
    @Test
    public void verifyLoginToWA(){
        Playwright playwright= Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(100)
        );
        Page page=browser.newPage();
        page.navigate("https://automationexercise.com/login");
        System.out.println(page.title());
        page.locator("[data-qa='login-email']").fill("chethanks632000@gmail.com");
        page.locator("[data-qa='login-password']").fill("chethan123");
        page.click("[data-qa='login-button']");
        System.out.println(page.title());
        page.waitForLoadState(LoadState.NETWORKIDLE);


        System.out.println("Current URL: " + page.url());
        System.out.println("Current Title: " + page.title());

        assertEquals("Automation Exercise",page.title()
        );
        browser.close();

    }
}