package io.github.danielcorrea96.serenitycucumber.screens;

import java.util.Locale;
import net.serenitybdd.screenplay.targets.Target;

/** Catálogo de productos de SauceDemo. */
public final class InventoryScreen {

    public static final Target PRODUCT_NAMES =
            Target.the("nombres de producto").locatedBy(".inventory_item_name");
    public static final Target PRODUCT_PRICES =
            Target.the("precios de producto").locatedBy(".inventory_item_price");
    public static final Target SORT_DROPDOWN =
            Target.the("orden del catálogo").locatedBy("[data-test='product-sort-container']");
    public static final Target CART_BADGE =
            Target.the("contador del carrito").locatedBy(".shopping_cart_badge");
    public static final Target CART_LINK =
            Target.the("icono del carrito").locatedBy(".shopping_cart_link");

    private static final Target ADD_BUTTON = Target.the("botón agregar {0}")
            .locatedBy("[data-test='add-to-cart-{0}']");
    private static final Target REMOVE_BUTTON = Target.the("botón quitar {0}")
            .locatedBy("[data-test='remove-{0}']");

    private InventoryScreen() {}

    /** Botón "Add to cart" de un producto, por su nombre visible. */
    public static Target addButtonOf(String productName) {
        return ADD_BUTTON.of(slug(productName));
    }

    /** Botón "Remove" de un producto, por su nombre visible. */
    public static Target removeButtonOf(String productName) {
        return REMOVE_BUTTON.of(slug(productName));
    }

    private static String slug(String productName) {
        return productName.toLowerCase(Locale.ROOT).replace(' ', '-');
    }
}
