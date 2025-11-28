# Memento Pattern

## Problem
How to provide **undo/redo functionality** or **state restoration** without exposing an object's internal state and breaking encapsulation.

## Solution
Use the **Memento (Snapshot) Pattern**, which captures the internal state of an object in a **memento**.  
This allows the object to **restore its state later** without revealing its internal details to the outside world.

---

## Memento Pattern Structure

### Components

1. **Originator**  
   The object whose state needs to be saved and restored.  
   *Example: `Editor` class.*

2. **Memento**  
   Captures and stores the internal state of the Originator.  
   *Example: `EditorMemento`.*

3. **Caretaker**  
   Manages and stores the mementos without modifying them.  
   *Example: `Caretaker`.*
