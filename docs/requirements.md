# Initial scope
Customer: browse catalog, add/remove items, undo last action, view totals, select discount and simulated payment, place and track orders. Administrator: restock, ship, deliver or cancel orders. Both roles use one console; no login. Reject insufficient stock and invalid state transitions. Single Java process with in-memory storage. Seven patterns and JUnit unit and acceptance tests. Product catalog initially seeded by Main; no separate add-product menu.

Architecture: console (app.ConsoleMenu) -> cart, checkout, discount, payment, command and order components -> shared in-memory inventory and order map. All components run in one JVM. Order state changes notify registered observers synchronously.

UML and refactoring documentation remain to be completed after verifying baseline.
