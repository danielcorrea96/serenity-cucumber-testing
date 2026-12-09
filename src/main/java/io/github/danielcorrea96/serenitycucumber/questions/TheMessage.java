package io.github.danielcorrea96.serenitycucumber.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

/** Texto que muestra un elemento de la página (errores, confirmaciones, subtotales). */
public final class TheMessage {

    private TheMessage() {}

    public static Question<String> shownIn(Target target) {
        return Question.about("el texto de " + target.getName())
                .answeredBy(actor -> Text.of(target).answeredBy(actor).trim());
    }
}
