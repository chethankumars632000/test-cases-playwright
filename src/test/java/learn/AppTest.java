package learn;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    void verifyPageTitle() {

        Playwright playwright = Playwright.create();

            Browser browser = playwright.chromium().launch(
                    new LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(50)
            );

            Page page = browser.newPage();
            page.navigate("https://playwright.dev");
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example.png")));

        System.out.println(page.title());

            assertEquals(
                    "Fast and reliable end-to-end testing for modern web apps | Playwright",
                    page.title()
            );
        }
    }