
package acceptance;

import cart.ShoppingCart;
import discount.NoDiscount;
import discount.PercentageDiscount;
import inventory.InventoryManager;
import java.util.ArrayList;
import java.util.List;
import model.Product;
import org.junit.jupiter.api.Test;
import payment.CashFactory;
import payment.PayPalFactory;
import service.CheckoutService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShoppingAcceptanceTest {

    @Test
    void purchaseAndDelivery() {
        var i = InventoryManager.getInstance();
        var p = new Product(201, "Mouse", 25);

        i.addProduct(p, 5);

        var c = new ShoppingCart();
        c.add(p, 2);

        var s = new CheckoutService();
        var events = new ArrayList<String>();

        var o = s.checkout(
                "Customer",
                c,
                new PercentageDiscount(.1),
                new PayPalFactory(),
                x -> events.add(x.status())
        );

        assertEquals(45, o.total(), .001);
        assertEquals(3, i.getStock(201));
        assertTrue(c.items().isEmpty());

        s.getOrder(o.id()).ship();
        o.deliver();

        assertEquals(
                List.of("PAID", "SHIPPED", "DELIVERED"),
                events
        );
    }

    @Test
    void insufficientStock() {
        var i = InventoryManager.getInstance();
        var p = new Product(202, "Keyboard", 50);

        i.addProduct(p, 1);

        var c = new ShoppingCart();
        c.add(p, 2);

        assertThrows(
                IllegalStateException.class,
                () -> new CheckoutService().checkout(
                        "Customer",
                        c,
                        new NoDiscount(),
                        new CashFactory(),
                        x -> {}
                )
        );

        assertEquals(1, i.getStock(202));
        assertFalse(c.items().isEmpty());
    }

    @Test
    void cancellationRestoresStock() {
        var i = InventoryManager.getInstance();
        var p = new Product(203, "Cable", 5);

        i.addProduct(p, 2);

        var c = new ShoppingCart();
        c.add(p, 1);

        var s = new CheckoutService();

        var o = s.checkout(
                "Customer",
                c,
                new NoDiscount(),
                new CashFactory(),
                x -> {}
        );

        s.cancel(o.id());

        assertEquals("CANCELLED", o.status());
        assertEquals(2, i.getStock(203));
    }
}
