# Strategy Pattern

## Motivation

Consider a simple **payment system** where users can pay using different methods such as:

- Credit Card
- PayPal
- UPI
- Net Banking

Without using the **Strategy Pattern**, you would typically use multiple  
`if-else` or `switch` conditions to handle these payment methods.  
This leads to:

- **Tightly coupled code**
- **Poor maintainability**
- Difficulty adding new payment methods
- Violation of the **Open–Closed Principle** (OCP), since the class must be modified every time a new payment type is added

The **Strategy Pattern** solves this by encapsulating each payment method into its own strategy class and allowing the payment process to be selected at runtime.
