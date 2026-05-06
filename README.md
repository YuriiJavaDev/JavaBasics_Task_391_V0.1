# Game Coordinates: Record Transformation (JavaBasics_Task_391_V0.1)

## 📖 Description
In game development, tracking object positions with precision is essential. This project demonstrates how to handle spatial data using **Java Records**. Given that records are immutable, "moving" an object requires creating a new record instance with updated coordinates derived from the original. This pattern, known as a **Wither-like transformation**, ensures that the original state remains intact while producing a new state, facilitating easier debugging and state management in grid-based systems.

## 📋 Requirements Compliance
- **Immutable Positioning**: Used the `record` type to ensure coordinates cannot be modified in-place.
- **State Transformation**: Implemented movement by instantiating a new `Point` based on the previous one.
- **Accessor Integration**: Utilized `horizontal()` and `vertical()` accessors to calculate new positions.

## 🚀 Architectural Stack
- Java 16+ (Records, Immutable Data Patterns)

## 🏗️ Implementation Details
- **Point**: A record representing (x, y) coordinates on a 2D grid.
- **GameLauncherApp**: The entry point simulating a horizontal shift on the coordinate map.

## 📋 Expected result
```text
Point[horizontal=3, vertical=7]
Point[horizontal=5, vertical=7]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_391/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── GameLauncherApp.java
    │                 └── game/
    │                     └── models/
    │                         └── Point.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.models.Point;

public class GameLauncherApp {

    public static void main(String[] args) {

        Point start = new Point(3, 7);

        Point moved = new Point(start.horizontal() + 2, start.vertical());

        System.out.println(start);
        System.out.println(moved);
    }
}
```
```java
package com.yurii.pavlenko.game.models;

public record Point(int horizontal, int vertical) {
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
