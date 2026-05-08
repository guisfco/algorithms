# Java K-Dimensional Tree (KD-Tree)

A simple implementation of a 2D-Tree (a specific case of a K-Dimensional Tree) in Java. This project provides efficient spatial data operations organized in a hierarchical tree structure.

## Overview

A KD-Tree is a space-partitioning data structure for organizing points in a k-dimensional space. This implementation focuses on 2D space (x, y coordinates) and supports basic operations like insertion, searching, nearest neighbor lookup, and deletion.

## Operations

### `insert(double x, double y)`
Inserts a new point into the tree. The tree alternates between comparing X and Y coordinates at each level of the tree (based on depth) to determine the placement of the new node.

**Step-by-step:**
1. **Initialize** the search at the root node with a depth of 0.
2. **Evaluate** the current node: if it is null, create a new node with the given coordinates and return it as the new subtree root.
3. **Select** the comparison axis based on depth (even depth for X, odd depth for Y).
4. **Compare** the input coordinate with the current node's coordinate on the selected axis.
5. **Branch** to the left subtree if the input value is smaller, or to the right subtree otherwise.
6. **Repeat** the process recursively, incrementing the depth, until the point is attached.

### `contains(double x, double y)`
Checks if a specific point exists in the tree. It uses the same branching logic as insertion to efficiently navigate the tree.

**Step-by-step:**
1. **Begin** at the root node with a depth of 0.
2. **Check** for termination: if the current node is null, the point does not exist (return false).
3. **Verify** match: if the current node's X and Y coordinates match the input, the point is found (return true).
4. **Determine** the active axis (X or Y) using the current depth.
5. **Decide** the search direction: move to the left subtree if the input coordinate is smaller than the current node's, or to the right subtree otherwise.
6. **Continue** searching recursively until a match is found or a null node is reached.

### `nearest(double x, double y)`
Finds the point in the tree that is closest to the given coordinates (using squared Euclidean distance). The algorithm prunes entire subtrees if they are guaranteed to be further away than the current best candidate.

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

### `delete(double x, double y)`
Removes a point from the tree. If the node is not a leaf, the algorithm finds a replacement from its subtrees using `findMin` to ensure the KD-Tree properties remain intact.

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
