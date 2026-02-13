package com.movieticket.hooks;

import com.microsoft.playwright.*;
import com.movieticket.context.PlaywrightContext;
import com.movieticket.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BrowserHooks {

    @Before
    public void setup() {

        System.out.println("Launching browser...");

        PlaywrightContext.playwright = Playwright.create();

        PlaywrightContext.browser =
                PlaywrightContext.playwright.chromium()
                        .launch(new BrowserType.LaunchOptions()
                                .setChannel("msedge")
                                .setHeadless(false)
                                .setSlowMo(2000));

        // Create context with video recording
        PlaywrightContext.context =
                PlaywrightContext.browser.newContext(
                        new Browser.NewContextOptions()
                                .setRecordVideoDir(Paths.get("videos"))
                                .setRecordVideoSize(1280, 720)
                );

        // IMPORTANT: page must come from context
        PlaywrightContext.page =
                PlaywrightContext.context.newPage();
    }

    @After
    public void teardown(Scenario scenario) {

        if (scenario.isFailed()) {
            ScreenshotUtil.capture("FAILED_" + scenario.getName());
        }

        try {
            // Close context first to finalize video
            if (PlaywrightContext.context != null) {
                PlaywrightContext.context.close();
            }

            // Rename video to scenario name
            if (PlaywrightContext.page != null
                    && PlaywrightContext.page.video() != null) {

                Path videoPath =
                        PlaywrightContext.page.video().path();

                String safeName =
                        scenario.getName()
                                .replaceAll("[^a-zA-Z0-9]", "_");

                Path newPath =
                        Paths.get("videos", safeName + ".webm");

                Files.move(videoPath, newPath);

                System.out.println("Video saved as: " + newPath);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (PlaywrightContext.browser != null) {
            PlaywrightContext.browser.close();
        }

        if (PlaywrightContext.playwright != null) {
            PlaywrightContext.playwright.close();
        }
    }
}
