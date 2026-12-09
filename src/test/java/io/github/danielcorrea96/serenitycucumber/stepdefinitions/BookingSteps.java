package io.github.danielcorrea96.serenitycucumber.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.github.danielcorrea96.serenitycucumber.api.Booking;
import io.github.danielcorrea96.serenitycucumber.questions.TheResponse;
import io.github.danielcorrea96.serenitycucumber.tasks.CreateBooking;
import io.github.danielcorrea96.serenitycucumber.tasks.DeleteBooking;
import io.github.danielcorrea96.serenitycucumber.tasks.RequestToken;
import io.github.danielcorrea96.serenitycucumber.tasks.UpdateBookingPrice;
import io.github.danielcorrea96.serenitycucumber.tasks.ViewBooking;
import net.serenitybdd.screenplay.Actor;

/** Pasos de API de Restful-Booker. */
public class BookingSteps {

    @Dado("que {actor} creó una reserva para {string} {string} por {int} dólares")
    public void createdABooking(Actor actor, String firstName, String lastName, int price) {
        actor.attemptsTo(CreateBooking.of(new Booking(firstName, lastName, price)));
    }

    @Cuando("{actor} consulta la reserva")
    public void viewsTheBooking(Actor actor) {
        actor.attemptsTo(ViewBooking.theCurrent());
    }

    @Cuando("{actor} consulta la reserva número {int}")
    public void viewsBookingNumber(Actor actor, int bookingId) {
        actor.attemptsTo(ViewBooking.withId(bookingId));
    }

    @Cuando("{actor} cambia el precio de la reserva a {int} dólares")
    public void changesThePrice(Actor actor, int newPrice) {
        actor.attemptsTo(UpdateBookingPrice.to(newPrice));
    }

    @Cuando("{actor} elimina la reserva")
    public void deletesTheBooking(Actor actor) {
        actor.attemptsTo(DeleteBooking.theCurrent());
    }

    @Cuando("{actor} pide un token con el usuario {string} y la contraseña {string}")
    public void requestsAToken(Actor actor, String username, String password) {
        actor.attemptsTo(RequestToken.with(username, password));
    }

    @Entonces("la respuesta a {actor} tiene el código {int}")
    public void responseHasStatus(Actor actor, int expected) {
        actor.should(seeThat(TheResponse.statusCode(), equalTo(expected)));
    }

    @Entonces("la reserva de {actor} está a nombre de {string} {string}")
    public void bookingIsInTheNameOf(Actor actor, String firstName, String lastName) {
        actor.should(
                seeThat(TheResponse.field("firstname"), equalTo(firstName)),
                seeThat(TheResponse.field("lastname"), equalTo(lastName)));
    }

    @Entonces("la reserva de {actor} tiene un precio de {int} dólares")
    public void bookingHasPrice(Actor actor, int expected) {
        actor.should(seeThat(TheResponse.field("totalprice"), equalTo(String.valueOf(expected))));
    }

    @Entonces("la API le responde a {actor} {string}")
    public void apiRepliesWith(Actor actor, String reason) {
        actor.should(seeThat(TheResponse.field("reason"), equalTo(reason)));
    }
}
