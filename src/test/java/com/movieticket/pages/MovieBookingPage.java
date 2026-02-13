package com.movieticket.pages;

import com.movieticket.context.PlaywrightContext;
import com.microsoft.playwright.Page;

public class MovieBookingPage {

    private Page page() {
        return PlaywrightContext.page;
    }

    public void selectMovieAndSeat() {
        page().selectOption("#movie", "Avengers");
        page().selectOption("#seat", "Seat 1");
    }

    public void bookTicket() {
        page().click("button");
    }

    public String getConfirmation() {
        return page().textContent("#message");
    }
}
