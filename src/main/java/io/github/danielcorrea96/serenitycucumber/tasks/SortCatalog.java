package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

/** Ordena el catálogo con el selector de SauceDemo. */
public class SortCatalog implements Task {

    /** Opciones del selector, con el valor que usa la página. */
    public enum Order {
        PRICE_LOW_TO_HIGH("lohi", "precio de menor a mayor"),
        PRICE_HIGH_TO_LOW("hilo", "precio de mayor a menor"),
        NAME_A_TO_Z("az", "nombre de A a Z"),
        NAME_Z_TO_A("za", "nombre de Z a A");

        private final String value;
        private final String description;

        Order(String value, String description) {
            this.value = value;
            this.description = description;
        }

        public String description() {
            return description;
        }
    }

    private final Order order;
    private final String orderDescription;

    public SortCatalog(Order order) {
        this.order = order;
        this.orderDescription = order.description();
    }

    public static SortCatalog by(Order order) {
        return Tasks.instrumented(SortCatalog.class, order);
    }

    @Override
    @Step("{0} ordena el catálogo por #orderDescription")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SelectFromOptions.byValue(order.value).from(InventoryScreen.SORT_DROPDOWN));
    }
}
