package io.github.danielcorrea96.serenitycucumber.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import java.util.List;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Agrega productos del catálogo al carrito. */
public class AddToCart implements Task {

    private final List<String> products;
    private final String productList;

    public AddToCart(List<String> products) {
        this.products = List.copyOf(products);
        this.productList = String.join(", ", products);
    }

    public static AddToCart products(String... products) {
        return Tasks.instrumented(AddToCart.class, List.of(products));
    }

    @Override
    @Step("{0} agrega al carrito: #productList")
    public <T extends Actor> void performAs(T actor) {
        products.forEach(product -> actor.attemptsTo(
                Click.on(InventoryScreen.addButtonOf(product)),
                // El botón cambia a "Remove" cuando el producto ya está en el carrito
                WaitUntil.the(InventoryScreen.removeButtonOf(product), isVisible())));
    }
}
