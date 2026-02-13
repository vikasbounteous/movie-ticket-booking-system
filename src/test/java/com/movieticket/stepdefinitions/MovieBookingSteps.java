//package com.movieticket.stepdefinitions;
//import io.cucumber.java.en.*;
//import org.junit.Assert;
//import com.movieticket.pages.MovieBookingPage;
//import com.movieticket.utils.ScreenshotUtil;
//
//public class MovieBookingSteps {
//
//    MovieBookingPage page = new MovieBookingPage();
//
//    @Given("user opens movie booking website")
//    public void openWebsite() {
//        page.openWebsite();
//        ScreenshotUtil.capture("homepage");
//    }
//
//    @When("user selects a movie")
//    public void selectMovie() {
//        page.selectMovie();
//    }
//
//    @When("user selects a seat")
//    public void selectSeat() {
//        page.selectSeat();
//    }
//
//    @When("user books the ticket")
//    public void bookTicket() {
//        page.bookTicket();
//        ScreenshotUtil.capture("booking");
//    }
//
//    @Then("booking confirmation should be displayed")
//    public void verifyBooking() {
//        Assert.assertEquals("Booking Successful",
//                page.getConfirmation());
//    }
//}
