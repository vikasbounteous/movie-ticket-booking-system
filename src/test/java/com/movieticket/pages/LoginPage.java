package com.movieticket.pages;

import com.movieticket.context.PlaywrightContext;
import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page = PlaywrightContext.page;

    public void openLoginPage() {
        page.navigate("file:///C:/Users/VikasMaurya/IdeaProjects/selenium/movie-booking-automation/demo/login.html");
    }

    public void login(String user, String pass) {
        page.fill("#username", user);
        page.fill("#password", pass);
        page.click("button");
    }

    public String getErrorMessage() {
        return page.textContent("#message");
    }

    public boolean isOnBookingPage() {
        return page.title().contains("Movie Booking");
    }
}
