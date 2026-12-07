package app;

import cart.ShoppingCart;
import command.AddItemCommand;
import command.CommandManager;
import command.RemoveItemCommand;
import discount.DiscountStrategy;
import discount.FixedDiscount;
import discount.NoDiscount;
import discount.PercentageDiscount;
import inventory.InventoryManager;
import java.util.Scanner;
import model.Order;
import model.Product;
import notification.CustomerNotifier;
import payment.CashFactory;
import payment.CreditCardFactory;
import payment.PayPalFactory;
import payment.PaymentFactory;
import service.CheckoutService;

public class ConsoleMenu {
    public void run() {
        InventoryManager inventory = InventoryManager.getInstance();
        inventory.addProduct(new Product(1, "Laptop", 800), 5);
        inventory.addProduct(new Product(2, "Mouse", 25), 20);
        inventory.addProduct(new Product(3, "Keyboard", 50), 10);
        ShoppingCart cart = new ShoppingCart();
        CommandManager commands = new CommandManager();
        CheckoutService checkout = new CheckoutService();
        DiscountStrategy discount = new NoDiscount();
        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Online Shopping System ===\n1 Browse\n2 Add\n3 Remove\n4 Undo\n5 Cart\n6 Discount\n7 Checkout\n8 Track\n9 Ship\n10 Deliver\n11 Cancel\n12 Restock\n0 Exit");
                if (!in.hasNextLine()) break;
                try {
                    int choice = Integer.parseInt(in.nextLine().trim());
                    switch (choice) {
                        case 0:
                            return;
                        case 1:
                            displayProducts(inventory);
                            break;
                        case 2, 3: {
                            int id = number(in, "Product ID: ");
                            int n = number(in, "Quantity: ");
                            Product p = inventory.getProduct(id);
                            if (p == null) {
                                throw new IllegalArgumentException("Unknown product");
                            }
                            if (choice == 2) {
                                if (n > inventory.getStock(id) - cart.items().getOrDefault(p, 0)) {
                                    throw new IllegalArgumentException("Insufficient stock");
                                }
                                commands.execute(new AddItemCommand(cart, p, n));
                            } else commands.execute(new RemoveItemCommand(cart, p, n));
                            break;
                        }
                        case 4:
                            System.out.println(commands.undo() ? "Undone" : "Nothing to undo");
                            break;
                        case 5:
                            cart.items().forEach((p, n) -> System.out.println(p.name() + " x " + n));
                            System.out.printf("Subtotal $%.2f | Total $%.2f%n", cart.subtotal(), discount.total(cart.subtotal()));
                            break;
                        case 6:
                            discount = switch (number(in, "1 None | 2 10% | 3 $5 off: ")) {
                            case 1 -> new NoDiscount();
                            case 2 -> new PercentageDiscount(.10);
                            case 3 -> new FixedDiscount(5);
                            default -> throw new IllegalArgumentException("Invalid discount");
                            };
                            break;
                        case 7: {
                            System.out.print("Customer name: ");
                            String customer = in.nextLine();
                            PaymentFactory factory = switch (number(in, "1 Card | 2 PayPal | 3 Cash: ")) {
                                case 1 -> new CreditCardFactory();
                                case 2 -> new PayPalFactory();
                                case 3 -> new CashFactory();
                                default -> throw new IllegalArgumentException("Invalid payment");
                            };
                            Order o = checkout.checkout(customer, cart, discount, factory, new CustomerNotifier());
                            commands.clear();
                            discount = new NoDiscount();
                            System.out.printf("Order %d placed. Total $%.2f%n", o.id(), o.total());
                            break;
                        }
                        case 8: {
                            Order o = checkout.getOrder(number(in, "Order ID: "));
                            System.out.println("Status: " + o.status());
                            break;
                        }
                        case 9:
                            checkout.getOrder(number(in, "Order ID: ")).ship();
                            break;
                        case 10:
                            checkout.getOrder(number(in, "Order ID: ")).deliver();
                            break;
                        case 11:
                            checkout.cancel(number(in, "Order ID: "));
                            break;
                        case 12:
                            inventory.restoreStock(number(in, "Product ID: "), number(in, "Quantity: "));
                            break;
                        default:
                            System.out.println("Invalid choice");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static int number(Scanner in, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(in.nextLine().trim());
    }

    private void displayProducts(InventoryManager inventory) {

        for (Product product : inventory.getProducts()) {

            System.out.printf(
                    "%d. %s $%.2f | stock %d%n",
                    product.id(),
                    product.name(),
                    product.price(),
                    inventory.getStock(product.id())
            );
        }
    }
}
