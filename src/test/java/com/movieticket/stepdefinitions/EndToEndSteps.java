package com.movieticket.stepdefinitions;

import com.movieticket.pages.LoginPage;
import com.movieticket.pages.MovieBookingPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class EndToEndSteps {

    LoginPage login = new LoginPage();
    MovieBookingPage booking = new MovieBookingPage();

    @Given("user opens login page")
    public void openLogin() {
        login.openLoginPage();
    }

    @When("user logs in with valid credentials")
    public void loginUser() {
        login.login("admin", "1234");
    }

    @Then("user should be redirected to movie booking page")
    public void verifyRedirect() {
        Assert.assertTrue(login.isOnBookingPage());
    }

    @When("user selects movie and seat")
    public void selectMovie() {
        booking.selectMovieAndSeat();
    }

    @When("user books the ticket")
    public void bookTicket() {
        booking.bookTicket();
    }

    @Then("booking should be successful")
    public void verifyBooking() {
        Assert.assertEquals(
                "Booking Successful",
                booking.getConfirmation()
        );
    }
}
