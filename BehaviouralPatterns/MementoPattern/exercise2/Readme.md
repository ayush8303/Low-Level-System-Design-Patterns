# Graphic Editor Application Exercise

You are designing a graphic editor application that enables users to create and manipulate various shapes such as **circles**, **squares**, and **rectangles**.  
Each shape has the following attributes:

- **Position:** (x, y)
- **Color**
- **Size**

Users should be able to modify these attributes. Additionally, you must implement an **undo feature** that reverts any changes made to a shape's attributes.

---

## Task

Implement the undo feature for shape attribute changes using the **Memento Design Pattern**, ensuring that:

- The solution is flexible enough to easily incorporate **new shapes** or **new attributes** in the future.
- All changes can always be reverted using the undo mechanism.

---

## Expected Output

After executing the code:

1. Save the shape's attributes to the editor **three times** using the specified values.
2. Perform **one undo operation** to revert to the previous state.
3. Display the **current shape attributes** to confirm that the undo operation correctly restored the earlier state.
