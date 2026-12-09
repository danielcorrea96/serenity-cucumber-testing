package io.github.danielcorrea96.serenitycucumber.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

/** Preguntas sobre la última respuesta HTTP recibida. */
public final class TheResponse {

    private TheResponse() {}

    public static Question<Integer> statusCode() {
        return Question.about("el código de estado de la respuesta")
                .answeredBy(actor -> SerenityRest.lastResponse().statusCode());
    }

    /** Valor de un campo del JSON de la respuesta, por ejemplo {@code firstname}. */
    public static Question<String> field(String jsonPath) {
        return Question.about("el campo " + jsonPath + " de la respuesta")
                .answeredBy(actor -> SerenityRest.lastResponse().jsonPath().getString(jsonPath));
    }
}
