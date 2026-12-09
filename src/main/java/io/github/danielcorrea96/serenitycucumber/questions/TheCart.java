package io.github.danielcorrea96.serenitycucumber.questions;

import io.github.danielcorrea96.serenitycucumber.screens.CartScreen;
import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import java.util.List;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/** Preguntas sobre el carrito de compras. */
public final class TheCart {

    private TheCart() {}

    /** Número del contador del icono; 0 si el contador no se muestra. */
    public static Question<Integer> badgeCount() {
        return Question.about("el contador del carrito")
                .answeredBy(actor -> InventoryScreen.CART_BADGE.resolveAllFor(actor).isEmpty()
                        ? 0
                        : Integer.parseInt(
                                Text.of(InventoryScreen.CART_BADGE).answeredBy(actor).trim()));
    }

    public static Question<List<String>> productNames() {
        return Question.about("los productos del carrito")
                .answeredBy(actor -> List.copyOf(Text.ofEach(CartScreen.ITEM_NAMES).answeredBy(actor)));
    }
}
