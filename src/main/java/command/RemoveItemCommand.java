package command;

import cart.ShoppingCart;
import model.Product;

public record RemoveItemCommand(ShoppingCart cart, Product product, int quantity) implements CartCommand {
    public void execute() {
        cart.remove(product, quantity);
    }

    public void undo() {
        cart.add(product, quantity);
    }
}
