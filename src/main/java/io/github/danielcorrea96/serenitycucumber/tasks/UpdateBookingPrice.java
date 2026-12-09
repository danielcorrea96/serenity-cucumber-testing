package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.api.Booking;
import io.github.danielcorrea96.serenitycucumber.api.BookingClient;
import io.github.danielcorrea96.serenitycucumber.config.TestConfig;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Cambia el precio total de la reserva actual (necesita token de administrador). */
public class UpdateBookingPrice implements Task {

    private final int newPrice;

    public UpdateBookingPrice(int newPrice) {
        this.newPrice = newPrice;
    }

    public static UpdateBookingPrice to(int newPrice) {
        return Tasks.instrumented(UpdateBookingPrice.class, newPrice);
    }

    @Override
    @Step("{0} cambia el precio de la reserva a #newPrice")
    public <T extends Actor> void performAs(T actor) {
        String token = BookingClient.authenticate(TestConfig.bookerUsername(), TestConfig.bookerPassword());
        Booking current = actor.recall(CreateBooking.BOOKING);
        BookingClient.update(actor.recall(CreateBooking.BOOKING_ID), current.withTotalPrice(newPrice), token);
    }
}
