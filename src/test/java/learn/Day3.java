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
    public void verifyLoginToVWO(){
        Playwright playwright= Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(500)
        );
        Page page=browser.newPage();
        page.navigate("https://welcome-assistant.i.mercedes-benz.com");
        System.out.println(page.title());
        page.locator("#userid").fill("KUMCHET");
        page.click("#next-btn");
        page.locator("#password").fill("Wipro@9731230959");
        page.click("#loginSubmitButton");
        System.out.println(page.title());
        page.waitForLoadState(LoadState.NETWORKIDLE);


        System.out.println("Current URL: " + page.url());
        System.out.println("Current Title: " + page.title());

//        assertEquals("Mercedes-Benz Group AG",page.title()
//        );
//        browser.close();

    }
}