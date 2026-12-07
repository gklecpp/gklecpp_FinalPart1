# AI-Assisted Development

**Project:** Online Shopping System  
**Course:** CS 5800 – Advanced Software Engineering  
**Author:** Grace Le  
**AI Tool:** ChatGPT

## 1. Project Design and Architecture

**Prompt:**

"Let's start Part 1 of my CS 5800 final using the Online Shopping System. Walk me through it step by step, starting with project requirements, architecture, and seven design patterns."

**Purpose:**

To establish the project requirements, determine the application structure, and identify appropriate design patterns for a monolithic shopping system.

**Outcome:**

A layered architecture was selected to separate presentation, business logic, and data management while maintaining a single deployable application.

## 2. Initial Implementation

**Summarized AI instructions:**

Generate a Java-based online shopping application using Singleton, Factory Method, Builder, Strategy, Observer, Command, and State. Organize the classes into packages based on their responsibilities and include Maven and JUnit support.

**Purpose:**

To establish an initial implementation that demonstrates the practical use of all seven design patterns.

**Outcome:**

The generated implementation was imported into IntelliJ, reviewed, and tested before being committed to GitHub.

## 3. Code Refactoring

**Summarized AI instructions:**

Identify opportunities to improve the application's readability, maintainability, and separation of concerns without removing existing functionality or design patterns.

**Outcome:**

Three refactoring improvements were implemented:

- Applied Extract Method to simplify CheckoutService.
- Applied Extract Class to separate Main and ConsoleMenu.
- Separated inventory management from console output.

The initial implementation was preserved in GitHub to maintain a record of the changes.

## 4. Software Testing

**Summarized AI instructions:**

Develop unit and acceptance tests that verify individual design patterns, complete checkout scenarios, inventory validation, and order cancellation. Provide manual testing scenarios to verify functionality after refactoring.

**Outcome:**

Seven unit tests and three acceptance tests were executed. All ten tests passed before and after refactoring. Manual testing also verified shopping cart operations, undo functionality, and inventory restocking.

## 5. UML and Architecture Documentation

**Summarized AI instructions:**

Create UML diagrams that represent the application's class relationships, user interactions, checkout sequence, and monolithic architecture.

**Outcome:**

Four diagrams were created and reviewed against the application structure and checkout implementation.

## 6. Developer Responsibilities

AI was used as a development resource for initial code generation, design recommendations, troubleshooting, and documentation. I was responsible for integrating the code, implementing refactoring changes, reviewing the application structure, executing tests, and managing the GitHub repository.

The generated code was validated through automated and manual testing rather than relying solely on AI-generated results.