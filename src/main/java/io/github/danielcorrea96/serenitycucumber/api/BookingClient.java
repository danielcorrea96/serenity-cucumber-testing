package io.github.danielcorrea96.serenitycucumber.api;

import static net.serenitybdd.rest.SerenityRest.given;

import io.github.danielcorrea96.serenitycucumber.config.TestConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.Map;

/** Cliente de la API de Restful-Booker con RestAssured (vía SerenityRest, que añade cada llamada al informe). */
public final class BookingClient {

    private BookingClient() {}

    /**
     * Obtiene un token de administrador. La API responde 200 aunque las credenciales sean malas; en ese
     * caso no hay token (devuelve {@code null}) y el motivo queda en la última respuesta.
     */
    public static String authenticate(String username, String password) {
        Response response = given().baseUri(TestConfig.bookerUrl())
                .contentType(ContentType.JSON)
                .body(Map.of("username", username, "password", password))
                .post("/auth");
        return response.jsonPath().getString("token");
    }

    /** Crea la reserva y devuelve su id. */
    public static int create(Booking booking) {
        Response response = given().baseUri(TestConfig.bookerUrl())
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .body(booking.toBody())
                .post("/booking");
        if (response.statusCode() != 200) {
            throw new IllegalStateException(
                    "POST /booking respondió " + response.statusCode() + ": " + response.asString());
        }
        return response.jsonPath().getInt("bookingid");
    }

    public static void get(int bookingId) {
        given().baseUri(TestConfig.bookerUrl())
                .header("Accept", "application/json")
                .get("/booking/{id}", bookingId);
    }

    public static void update(int bookingId, Booking booking, String token) {
        given().baseUri(TestConfig.bookerUrl())
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .cookie("token", token)
                .body(booking.toBody())
                .put("/booking/{id}", bookingId);
    }

    public static void delete(int bookingId, String token) {
        given().baseUri(TestConfig.bookerUrl())
                .cookie("token", token)
                .delete("/booking/{id}", bookingId);
    }
}
