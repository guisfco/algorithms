# Scala K-Dimensional Tree (KD-Tree)

A simple implementation of a 2D-Tree (a specific case of a K-Dimensional Tree) in Scala 3. This project mirrors the logic of a Java-based KD-Tree, providing efficient spatial data operations.

## Overview

A KD-Tree is a space-partitioning data structure for organizing points in a k-dimensional space. This implementation focuses on 2D space (x, y coordinates) and supports basic operations like insertion, searching, nearest neighbor lookup, and deletion.

## Operations

### `insert(x: Double, y: Double)`
Inserts a new point into the tree. The tree alternates between comparing X and Y coordinates at each level of the tree to determine the placement of the new node.

**Step-by-step:**
1. **Initialize** the search at the root node with a depth of 0.
2. **Evaluate** the current node: if it is null, create a new node with the given coordinates and return it as the new subtree root.
3. **Select** the comparison axis based on depth (even depth for X, odd depth for Y).
4. **Compare** the input coordinate with the current node's coordinate on the selected axis.
5. **Branch** to the left subtree if the input value is smaller, or to the right subtree otherwise.
6. **Repeat** the process recursively, incrementing the depth, until the point is attached.

### `contains(x: Double, y: Double): Boolean`
Checks if a specific point exists in the tree. It follows the same branching logic as insertion to efficiently locate the point.

**Step-by-step:**
1. **Begin** at the root node with a depth of 0.
2. **Check** for termination: if the current node is null, the point does not exist (return false).
3. **Verify** match: if the current node's X and Y coordinates match the input, the point is found (return true).
4. **Determine** the active axis (X or Y) using the current depth.
5. **Decide** the search direction: move to the left subtree if the input coordinate is smaller than the current node's, or to the right subtree otherwise.
6. **Continue** searching recursively until a match is found or a null node is reached.

### `nearest(x: Double, y: Double): Node`
Finds the point in the tree that is closest to the given coordinates (using squared Euclidean distance). It uses pruning to avoid searching branches that cannot possibly contain a closer point.

**Step-by-step:**
1. **Check** if the tree is empty; if so, return null.
2. **Define** the initial "best" candidate as the root and calculate its distance to the target.
3. **Traverse** the tree recursively:
    - **Update** the best candidate if the current node is closer to the target than the current best.
    - **Identify** the "good" side (the branch where the target would be inserted) and the "bad" side.
    - **Search** the good side first to find potential closer candidates.
    - **Calculate** the shortest possible distance from the target to the splitting line of the current node.
    - **Examine** the bad side only if this distance is smaller than the current best distance, as it might contain a closer point.
4. **Return** the closest node found after the full search.

### `delete(x: Double, y: Double)`
Removes a point from the tree. This is the most complex operation, as it requires finding a suitable replacement node (using `findMin`) to maintain the KD-Tree invariants when a non-leaf node is deleted.

**Step-by-step:**
1. **Locate** the node to be removed using the standard search logic.
2. **Handle** leaf nodes: if the target node has no children, remove it by returning null to its parent.
3. **Handle** nodes with a right subtree:
    - **Find** the replacement node by searching the right subtree for the minimum value in the current splitting dimension.
    - **Overwrite** the target node's coordinates with those of the replacement node.
    - **Remove** the replacement node from the right subtree recursively.
4. **Handle** nodes with only a left subtree:
    - **Find** the replacement node with the minimum value in the current dimension within the left subtree.
    - **Replace** the target node's values with the replacement's values.
    - **Relocate** the entire left subtree to the right side.
    - **Delete** the replacement node from the new right subtree.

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
