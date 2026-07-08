package com.movieticket.pages;

import com.movieticket.context.PlaywrightContext;
import com.microsoft.playwright.Page;

public class MovieBookingPage {

    private Page page() {
        return PlaywrightContext.page;
    }

    public void selectMovieAndSeat() {
        selectMovieAndSeat("Avengers", "Seat 1");
    }

    public void selectMovieAndSeat(String movie, String seat) {
        page().selectOption("#movie", movie);
        page().selectOption("#seat", seat);
    }

    public void bookTicket() {
        page().click("button");
    }

    public String getConfirmation() {
        return page().textContent("#message");
    }
}
