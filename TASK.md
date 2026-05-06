### You're developing a simple game where objects move along a coordinate grid. You need to easily track their positions.

#### - Create a record class that will represent a point on the map with horizontal and vertical coordinates.

#### - In the main program, create a starting point for your object, for example, with coordinates (3, 7).

#### - Now you need to simulate its movement: create a new point that will represent the same location, but with the horizontal coordinate increased by 2 units.

#### - Display both the starting and new points to clearly show their positions.

```java
public class GameLauncherApp {
    public static void main(String[] args) {
        // Initialize the starting point to (3, 7)
        Point start = new Point(3, 7);

        // Create a new point with a horizontal offset of 2, leaving the vertical coordinate unchanged
        Point moved = new Point(start.horizontal() + 2, start.vertical());

        // Print both points: first the starting point, then the new one
        System.out.println(start);
        System.out.println(moved);
    }
}
```
