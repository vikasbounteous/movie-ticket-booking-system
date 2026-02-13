package com.movieticket.utils;

import com.microsoft.playwright.Page;
import com.movieticket.context.PlaywrightContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String capture(String name) {

        Page page = PlaywrightContext.page;

        if (page == null) {
            throw new RuntimeException("Page is null. Browser not initialized!");
        }

        try {
            // Create screenshots directory
            Path screenshotDir = Paths.get("screenshots");

            if (!Files.exists(screenshotDir)) {
                Files.createDirectories(screenshotDir);
            }

            // Generate timestamp (prevents overwrite)
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String fileName = name + "_" + timestamp + ".png";

            Path screenshotPath = screenshotDir.resolve(fileName);

            // Capture screenshot
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(screenshotPath)
                    .setFullPage(true));

            System.out.println("Screenshot saved: " + screenshotPath);

            return screenshotPath.toString();

        } catch (Exception e) {
            throw new RuntimeException("Failed to capture screenshot", e);
        }
    }
}
