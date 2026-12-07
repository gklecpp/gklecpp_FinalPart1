# Online Shopping System — initial implementation
Java 21 / Maven / JUnit 5. Open pom.xml as a Maven project in IntelliJ. Run app.ConsoleMenu or run `mvn test` to execute tests. Console options are printed on startup. Payments and refunds are simulated; no actual money is collected. Inventory and orders are in memory, with one local user and no authentication. Administrator operations share the same console.

Patterns: Singleton (InventoryManager), Factory Method (PaymentFactory and concrete factories), Builder (Order.Builder), Strategy (DiscountStrategy), Observer (OrderObserver), Command (CartCommand), State (OrderState).

This is the initial baseline, not the refactored submission. Suggested next refactor: separate console display from inventory, use exact monetary arithmetic, split menu handling and inject dependencies. Record actual changes after making them. Tests are starter tests; expand as needed. See docs for prompt log and planned requirements.
