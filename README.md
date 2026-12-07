# CS 5800 Final Project – Part 1
## Online Shopping System

**Author:** Grace Le

### Project Context

The Online Shopping System is a monolithic Java application that allows customers to browse products, manage their shopping carts, apply discounts, make simulated payments, and track orders. Store administrators can also restock inventory and update order statuses.

### Requirements and Use Cases

- Browse available products.
- Add, remove, and undo cart modifications.
- Calculate totals and apply discounts.
- Select payment methods and place orders.
- Track, ship, deliver, and cancel orders.
- Manage inventory and prevent purchases with insufficient stock.

The application is designed to be maintainable, extensible, reliable, and easy to use.

### Architecture

The application uses a monolithic architecture in which all components run within a single Java process.

- **Presentation Layer:** Handles console menus and user input.
- **Business Logic Layer:** Handles cart operations, discounts, payments, and orders.
- **Data Layer:** Manages inventory and stores orders in memory.

The UML and architecture diagrams are located in the `docs/uml` directory.

### Design Patterns

| Pattern | Implementation | Purpose |
|---|---|---|
| Singleton | InventoryManager | Maintains one shared inventory instance. |
| Factory Method | PaymentFactory | Creates different payment processors. |
| Builder | Order.Builder | Simplifies order construction. |
| Strategy | DiscountStrategy | Supports different discount calculations. |
| Observer | OrderObserver | Notifies customers of order status changes. |
| Command | CartCommand | Supports cart modifications and undo operations. |
| State | OrderState | Controls valid order status transitions. |

### Refactoring

Three major refactoring changes were implemented after generating the initial application.

1. **CheckoutService:** Extracted smaller methods from the checkout method to improve readability and maintainability.
2. **Main and ConsoleMenu:** Separated application startup from console interaction to improve separation of responsibilities.
3. **InventoryManager:** Moved product display functionality into ConsoleMenu to separate inventory management from presentation.

All seven design patterns were preserved during refactoring.

### Application Flow

The customer selects products and adds them to the shopping cart. During checkout, the system validates inventory, calculates the discounted total, creates a payment processor, and constructs an order. After successful payment, inventory is updated, the cart is cleared, and the customer receives an order notification.

### Testing

| Test Type | Passed | Failed |
|---|---:|---:|
| Unit Tests | 7 | 0 |
| Acceptance Tests | 3 | 0 |
| Total | 10 | 0 |

All ten tests passed before and after each refactoring change. Manual console testing also verified cart operations, undo functionality, product browsing, and inventory restocking.

### Setup Instructions

1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure Java 21 and load Maven dependencies.
4. Run `src/main/java/app/Main.java`.
5. Run the tests under `src/test/java`.

Payments are simulated, and application data is stored in memory.

### AI Assistance

ChatGPT was used to assist with generating the initial code, suggesting design patterns, and providing refactoring recommendations. I organized the project, integrated the code, implemented changes, resolved errors, and performed unit, acceptance, and manual testing to verify the application's functionality.

AI was also used as a reference when creating UML diagrams and troubleshooting implementation issues.     

### GitHub Repository

https://github.com/gklecpp/gklecpp_FinalPart1