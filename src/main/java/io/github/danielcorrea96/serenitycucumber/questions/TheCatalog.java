package io.github.danielcorrea96.serenitycucumber.questions;

import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import java.util.List;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/** Preguntas sobre el catálogo de productos. */
public final class TheCatalog {

    private TheCatalog() {}

    public static Question<Integer> productCount() {
        return Question.about("la cantidad de productos del catálogo")
                .answeredBy(actor -> InventoryScreen.PRODUCT_NAMES.resolveAllFor(actor).size());
    }

    /** Precios en el orden en que se muestran, por ejemplo {@code [7.99, 9.99]}. */
    public static Question<List<Double>> prices() {
        return Question.about("los precios del catálogo")
                .answeredBy(actor -> Text.ofEach(InventoryScreen.PRODUCT_PRICES)
                        .answeredBy(actor)
                        .stream()
                        .map(text -> Double.parseDouble(text.replace("$", "").trim()))
                        .toList());
    }
}
