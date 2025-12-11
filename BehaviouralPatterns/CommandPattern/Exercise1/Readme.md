# Command Pattern

## Motivation

Imagine you're developing a basic **text editor** with buttons for:

- **Bold**
- **Italic**
- **Underline**

Without using the **Command Pattern**, these buttons would directly interact with the `TextEditor` class.  
This creates several problems:

- The button logic becomes tightly coupled to the editor.
- Behavior is **hardcoded** inside UI classes.
- Reusability becomes difficult (e.g., the same button cannot work with another editor or component).
- Violates the **Single Responsibility Principle** and **Open–Closed Principle**.

---

### Example (Non–Command Pattern)

```java
class Button {
    void onClick() {
        text.bold(); 
        // This button may need different behavior for another editor,
        // but here we are hardcoding the logic.
    }
}
