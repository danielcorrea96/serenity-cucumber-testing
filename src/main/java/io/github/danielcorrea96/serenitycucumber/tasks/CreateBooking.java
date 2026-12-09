package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.api.Booking;
import io.github.danielcorrea96.serenitycucumber.api.BookingClient;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Crea una reserva y recuerda su id en el actor (clave {@link #BOOKING_ID}). */
public class CreateBooking implements Task {

    public static final String BOOKING_ID = "bookingId";
    public static final String BOOKING = "booking";

    private final Booking booking;
    private final String guest;

    public CreateBooking(Booking booking) {
        this.booking = booking;
        this.guest = booking.firstName() + " " + booking.lastName();
    }

    public static CreateBooking of(Booking booking) {
        return Tasks.instrumented(CreateBooking.class, booking);
    }

    @Override
    @Step("{0} crea una reserva para #guest")
    public <T extends Actor> void performAs(T actor) {
        int id = BookingClient.create(booking);
        actor.remember(BOOKING_ID, id);
        actor.remember(BOOKING, booking);
    }
}
