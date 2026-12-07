package unit;

import cart.ShoppingCart;
import command.AddItemCommand;
import command.CommandManager;
import command.RemoveItemCommand;
import discount.FixedDiscount;
import discount.PercentageDiscount;
import inventory.InventoryManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import model.Order;
import model.Product;
import org.junit.jupiter.api.Test;
import payment.CreditCardFactory;
import payment.CreditCardProcessor;
import payment.PayPalFactory;
import payment.PayPalProcessor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PatternTest {
    @Test
    void singleton() {
        assertSame(InventoryManager.getInstance(), InventoryManager.getInstance());
    }

    @Test
    void factory() {
        assertInstanceOf(CreditCardProcessor.class, new CreditCardFactory().createProcessor());
        assertInstanceOf(PayPalProcessor.class, new PayPalFactory().createProcessor());
    }

    @Test
    void strategy() {
        assertEquals(90, new PercentageDiscount(.1).total(100), .001);
        assertEquals(0, new FixedDiscount(20).total(10), .001);
    }

    @Test
    void command() {
        var c = new ShoppingCart();
        var p = new Product(101, "Test", 10);
        var m = new CommandManager();
        m.execute(new AddItemCommand(c, p, 2));
        m.execute(new RemoveItemCommand(c, p, 1));
        assertTrue(m.undo());
        assertEquals(20, c.subtotal(), .001);
        assertTrue(m.undo());
        assertTrue(c.items().isEmpty());
    }

    private Order order() {
        return new Order.Builder().id(1).customer("Test").payment("Cash").items(Map.of(new Product(102, "Test", 10), 1)).total(10).build();
    }

    @Test
    void builder() {
        assertEquals(10, order().total(), .001);
        assertThrows(IllegalArgumentException.class, () -> new Order.Builder().build());
    }

    @Test
    void observer() {
        var o = order();
        var seen = new ArrayList<String>();
        o.subscribe(x -> seen.add(x.status()));
        o.pay();
        assertEquals(List.of("PAID"), seen);
    }

    @Test
    void state() {
        var o = order();
        assertThrows(IllegalStateException.class, o::deliver);
        o.pay();
        o.ship();
        o.deliver();
        assertEquals("DELIVERED", o.status());
        assertThrows(IllegalStateException.class, o::cancel);
    }
}
