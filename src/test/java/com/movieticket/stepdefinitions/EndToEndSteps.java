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

    @When("user logs in with invalid credentials")
    public void loginWithInvalidCredentials() {
        login.login("wrong", "wrong");
    }

    @Then("user should be redirected to movie booking page")
    public void verifyRedirect() {
        Assert.assertTrue(login.isOnBookingPage());
    }

    @Then("user should see invalid credentials message")
    public void verifyInvalidLoginMessage() {
        Assert.assertEquals("Invalid Credentials", login.getErrorMessage());
    }

    @When("user selects movie and seat")
    public void selectMovie() {
        booking.selectMovieAndSeat();
    }

    @When("user selects movie {string} and seat {string}")
    public void selectMovieAndSeat(String movie, String seat) {
        booking.selectMovieAndSeat(movie, seat);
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
