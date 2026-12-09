package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.api.BookingClient;
import io.github.danielcorrea96.serenitycucumber.config.TestConfig;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Elimina la reserva actual (necesita token de administrador). */
public class DeleteBooking implements Task {

    public static DeleteBooking theCurrent() {
        return Tasks.instrumented(DeleteBooking.class);
    }

    @Override
    @Step("{0} elimina la reserva")
    public <T extends Actor> void performAs(T actor) {
        String token = BookingClient.authenticate(TestConfig.bookerUsername(), TestConfig.bookerPassword());
        BookingClient.delete(actor.recall(CreateBooking.BOOKING_ID), token);
    }
}
