package command;

import cart.ShoppingCart;
import model.Product;

public record AddItemCommand(ShoppingCart cart, Product product, int quantity) implements CartCommand {
    public void execute() {
        cart.add(product, quantity);
    }

    public void undo() {
        cart.remove(product, quantity);
    }
}
