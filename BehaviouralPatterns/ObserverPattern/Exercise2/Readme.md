# Stock Price Monitoring System Application Exercise

You are developing a **Stock Price Monitoring System** that uses the **Observer Design Pattern** to notify investors (observers) whenever a significant change occurs in stock prices (subject).  
The system should support multiple investors tracking different stocks and receiving notifications about price fluctuations.

---

## Requirements

### **Subject (Stock Market)**

- Maintains a **list of observers** (investors).
- Provides methods to **register**, **remove**, and **notify** observers.
- The `setStockPrice` method should:
    - Update the stock price for a specific stock.
    - Notify all registered observers **only if the price change exceeds a predefined threshold**.

---

### **Observers**

- Create two observer classes (e.g., `InvestorA` and `InvestorB`) implementing a common **Observer interface**.
- Each observer must implement an `update` method to receive stock price change notifications.

---

### **Data Representation**

Each stock contains:
- **Stock symbol**
- **Current price**
- **Threshold** for notification (e.g., percentage change)

---

## Output Expectations

- Register two observers: **InvestorA** and **InvestorB**.
- Both observers should receive notifications when a stock price change **exceeds the threshold**.
- After removing one observer, only the remaining observer should continue receiving updates.
- Output should clearly indicate which investors received notifications, demonstrating the Observer Design Pattern in action.

---

## Instructions

- Complete **only the TODOs** provided in the code.
- **Do not modify** any part of the code outside the specified TODO sections.
