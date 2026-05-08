# Java K-Dimensional Tree (KD-Tree)

A simple implementation of a 2D-Tree (a specific case of a K-Dimensional Tree) in Java. This project provides efficient spatial data operations organized in a hierarchical tree structure.

## Overview

A KD-Tree is a space-partitioning data structure for organizing points in a k-dimensional space. This implementation focuses on 2D space (x, y coordinates) and supports basic operations like insertion, searching, nearest neighbor lookup, and deletion.

## Operations

### `insert(double x, double y)`
Inserts a new point into the tree. The tree alternates between comparing X and Y coordinates at each level of the tree (based on depth) to determine the placement of the new node.

### `contains(double x, double y)`
Checks if a specific point exists in the tree. It uses the same branching logic as insertion to efficiently navigate the tree.

### `nearest(double x, double y)`
Finds the point in the tree that is closest to the given coordinates (using squared Euclidean distance). The algorithm prunes entire subtrees if they are guaranteed to be further away than the current best candidate.

### `delete(double x, double y)`
Removes a point from the tree. If the node is not a leaf, the algorithm finds a replacement from its subtrees using `findMin` to ensure the KD-Tree properties remain intact.

### `findMin(int targetDimension)`
An internal helper method that searches a subtree for the node with the minimum value in a specific dimension (X or Y).

## Project Structure

- `src/main/java/com/guisfco/Node.java`: The basic building block of the tree.
- `src/main/java/com/guisfco/KDTree.java`: The main class containing the tree logic and recursive operations.
- `src/main/java/com/guisfco/Main.java`: A simple demonstration of the tree in action.
- `src/test/java/com/guisfco/KDTreeTest.java`: Unit tests using JUnit 5 to verify all operations.

## How to Run

This project uses **Maven**.

### Compile and Run
```bash
mvn compile exec:java -Dexec.mainClass="com.guisfco.Main"
```

### Run the Tests
```bash
mvn test
```

## Implementation Notes

- **Readability**: The implementation prioritizes clarity and follows standard Java naming conventions.
- **JUnit 5**: Uses modern testing standards for comprehensive verification.
- **Recursion**: Most operations are implemented recursively to match the natural structure of the tree.
