package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.api.BookingClient;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Consulta una reserva por id; la respuesta queda disponible para las Questions. */
public class ViewBooking implements Task {

    private static final int CURRENT = -1;

    private final int bookingId;

    public ViewBooking(int bookingId) {
        this.bookingId = bookingId;
    }

    /** Consulta la reserva que el actor creó antes. */
    public static ViewBooking theCurrent() {
        return Tasks.instrumented(ViewBooking.class, CURRENT);
    }

    public static ViewBooking withId(int bookingId) {
        return Tasks.instrumented(ViewBooking.class, bookingId);
    }

    @Override
    @Step("{0} consulta la reserva")
    public <T extends Actor> void performAs(T actor) {
        int id = bookingId != CURRENT ? bookingId : actor.recall(CreateBooking.BOOKING_ID);
        BookingClient.get(id);
    }
}
