# Observer Pattern

## Motivation

Suppose we have a **Weather Station** that records temperature and multiple **Display Devices** (e.g., mobile app display, LED screen, web dashboard) that want to show the latest temperature.

Without using the **Observer Pattern**, the weather station would need to **explicitly inform each device** whenever the temperature changes.  
This results in:

- **Tight coupling** between the weather station and display devices
- Difficulty adding new display devices
- Reduced maintainability

The Observer Pattern solves this by establishing a **publish–subscribe relationship**, where the weather station notifies all subscribed observers automatically whenever the temperature updates.
