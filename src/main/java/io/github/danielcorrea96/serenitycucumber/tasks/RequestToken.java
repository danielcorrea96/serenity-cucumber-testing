package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.api.BookingClient;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Pide un token de administrador con las credenciales indicadas. */
public class RequestToken implements Task {

    private final String username;
    private final String password;

    public RequestToken(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static RequestToken with(String username, String password) {
        return Tasks.instrumented(RequestToken.class, username, password);
    }

    @Override
    @Step("{0} pide un token con el usuario #username")
    public <T extends Actor> void performAs(T actor) {
        BookingClient.authenticate(username, password);
    }
}
