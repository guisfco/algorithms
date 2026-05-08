# Scala K-Dimensional Tree (KD-Tree)

A simple implementation of a 2D-Tree (a specific case of a K-Dimensional Tree) in Scala 3. This project mirrors the logic of a Java-based KD-Tree, providing efficient spatial data operations.

## Overview

A KD-Tree is a space-partitioning data structure for organizing points in a k-dimensional space. This implementation focuses on 2D space (x, y coordinates) and supports basic operations like insertion, searching, nearest neighbor lookup, and deletion.

## Operations

### `insert(x: Double, y: Double)`
Inserts a new point into the tree. The tree alternates between comparing X and Y coordinates at each level of the tree to determine the placement of the new node.

### `contains(x: Double, y: Double): Boolean`
Checks if a specific point exists in the tree. It follows the same branching logic as insertion to efficiently locate the point.

### `nearest(x: Double, y: Double): Node`
Finds the point in the tree that is closest to the given coordinates (using squared Euclidean distance). It uses pruning to avoid searching branches that cannot possibly contain a closer point.

### `delete(x: Double, y: Double)`
Removes a point from the tree. This is the most complex operation, as it requires finding a suitable replacement node (using `findMin`) to maintain the KD-Tree invariants when a non-leaf node is deleted.

### `findMin(targetDimension: Int): Node`
Internal helper used during deletion to find the node with the minimum value in a specific dimension (X or Y) within a subtree.

## Project Structure

- `src/main/scala/com/guisfco/Node.scala`: Defines the basic tree node.
- `src/main/scala/com/guisfco/KDTree.scala`: Contains the core logic for all tree operations.
- `src/main/scala/com/guisfco/Main.scala`: Entry point with a simple usage example.
- `src/test/scala/com/guisfco/KDTreeTest.scala`: Comprehensive test suite using MUnit.

## How to Run

This project uses **SBT** (Scala Build Tool).

### Run the Application
```bash
sbt run
```

### Run the Tests
```bash
sbt test
```

## Implementation Notes

- **Simplicity**: The code is designed to be easy to read and similar to the Java implementation.
- **Scala 3**: Uses modern Scala 3 syntax (braceless style).
- **Mutable Nodes**: Following the Java pattern, the `Node` coordinates and pointers are mutable to simplify the deletion and replacement logic.
