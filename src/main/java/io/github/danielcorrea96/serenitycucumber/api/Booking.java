package io.github.danielcorrea96.serenitycucumber.api;

import java.util.LinkedHashMap;
import java.util.Map;

/** Datos de una reserva de Restful-Booker. */
public record Booking(String firstName, String lastName, int totalPrice) {

    /** Cuerpo JSON de la petición (el resto de campos son fijos y no importan para las pruebas). */
    public Map<String, Object> toBody() {
        Map<String, Object> dates = new LinkedHashMap<>();
        dates.put("checkin", "2027-01-10");
        dates.put("checkout", "2027-01-15");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("firstname", firstName);
        body.put("lastname", lastName);
        body.put("totalprice", totalPrice);
        body.put("depositpaid", true);
        body.put("bookingdates", dates);
        body.put("additionalneeds", "Breakfast");
        return body;
    }

    public Booking withTotalPrice(int newPrice) {
        return new Booking(firstName, lastName, newPrice);
    }
}
