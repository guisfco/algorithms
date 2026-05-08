package com.guisfco;

public class KDTree {

    private static final int X_AXIS = 0;
    private static final int Y_AXIS = 1;

    private Node root;

    public void insert(double x, double y) {
        root = insert(root, x, y, 0);
    }

    private Node insert(Node node, double x, double y, int depth) {
        if (node == null) {
            return new Node(x, y);
        }

        boolean compareX = shouldCompareX(depth);

        if (compareX) {
            if (x < node.x) {
                node.left = insert(node.left, x, y, depth + 1);
            } else {
                node.right = insert(node.right, x, y, depth + 1);
            }
        } else {
            if (y < node.y) {
                node.left = insert(node.left, x, y, depth + 1);
            } else {
                node.right = insert(node.right, x, y, depth + 1);
            }
        }

        return node;
    }

    public void delete(double x, double y) {
        root = delete(root, x, y, 0);
    }

    private Node delete(Node node, double x, double y, int depth) {
        if (node == null) {
            return null;
        }

        boolean compareX = shouldCompareX(depth);

        if (node.x == x && node.y == y) {
            int currentDimension = compareX ? X_AXIS : Y_AXIS;

            // Node has right subtree
            if (node.right != null) {
                // Find minimum node in current dimension
                Node min = findMin(node.right, currentDimension, depth + 1);

                // Replace current node values
                node.x = min.x;
                node.y = min.y;

                // Remove duplicated node from right subtree
                node.right = delete(node.right, min.x, min.y, depth + 1);

                return node;
            }

            // Node only has left subtree
            if (node.left != null) {
                Node min = findMin(node.left, currentDimension, depth + 1);

                // Replace current node values
                node.x = min.x;
                node.y = min.y;

                // Move left subtree to right subtree after deletion
                node.right = delete(node.left, min.x, min.y, depth + 1);

                node.left = null;

                return node;
            }

            // Leaf node
            return null;
        }

        // Keep searching the correct node
        if (compareX) {
            if (x < node.x) {
                node.left = delete(node.left, x, y, depth + 1);
            } else {
                node.right = delete(node.right, x, y, depth + 1);
            }
        } else {
            if (y < node.y) {
                node.left = delete(node.left, x, y, depth + 1);
            } else {
                node.right = delete(node.right, x, y, depth + 1);
            }
        }

        return node;
    }

    private Node findMin(Node node, int targetDimension, int depth) {
        if (node == null) {
            return null;
        }

        int currentDimension = depth % 2;

        // If true, minimum must be on left subtree
        if (currentDimension == targetDimension) {
            if (node.left == null) {
                return node;
            }

            return findMin(node.left, targetDimension, depth + 1);
        }

        // Otherwise, need to search both subtrees
        Node leftMin = findMin(node.left, targetDimension, depth + 1);
        Node rightMin = findMin(node.right, targetDimension, depth + 1);

        return minNode(node, leftMin, rightMin, targetDimension);
    }

    private Node minNode(Node currentNode, Node leftMin, Node rightMin, int dimension) {
        Node smallest = currentNode;

        if (leftMin != null && isSmallerByDimension(leftMin, smallest, dimension)) {
            smallest = leftMin;
        }

        if (rightMin != null && isSmallerByDimension(rightMin, smallest, dimension)) {
            smallest = rightMin;
        }

        return smallest;
    }

    private boolean isSmallerByDimension(Node firstNode, Node secondNode, int dimension) {
        if (dimension == X_AXIS) {
            return firstNode.x < secondNode.x;
        }

        return firstNode.y < secondNode.y;
    }

    public boolean contains(double x, double y) {
        return contains(root, x, y, 0);
    }

    private boolean contains(Node node, double x, double y, int depth) {
        if (node == null) {
            return false;
        }

        if (node.x == x && node.y == y) {
            return true;
        }

        boolean compareX = shouldCompareX(depth);

        if (compareX) {
            if (x < node.x) {
                return contains(node.left, x, y, depth + 1);
            } else {
                return contains(node.right, x, y, depth + 1);
            }
        } else {
            if (y < node.y) {
                return contains(node.left, x, y, depth + 1);
            } else {
                return contains(node.right, x, y, depth + 1);
            }
        }
    }

    public Node nearest(double x, double y) {
        if (root == null) {
            return null;
        }

        double bestDistance = distance(root, x, y);
        return nearest(root, x, y, 0, root, bestDistance);
    }

    private Node nearest(Node node, double x, double y, int depth, Node best, double bestDistance) {
        if (node == null) {
            return best;
        }

        double nodeDistance = distance(node, x, y);
        if (nodeDistance < bestDistance) {
            best = node;
            bestDistance = nodeDistance;
        }

        boolean compareX = shouldCompareX(depth);

        Node goodSide;
        Node badSide;

        if (compareX) {
            if (x < node.x) {
                goodSide = node.left;
                badSide = node.right;
            } else {
                goodSide = node.right;
                badSide = node.left;
            }
        } else {
            if (y < node.y) {
                goodSide = node.left;
                badSide = node.right;
            } else {
                goodSide = node.right;
                badSide = node.left;
            }
        }

        best = nearest(goodSide, x, y, depth + 1, best, bestDistance);
        bestDistance = distance(best, x, y);

        double distanceToSplittingLine = compareX ? square(node.x - x) : square(node.y - y);

        if (distanceToSplittingLine < bestDistance) {
            best = nearest(badSide, x, y, depth + 1, best, bestDistance);
        }

        return best;
    }

    private double distance(Node node, double x, double y) {
        return square(node.x - x) + square(node.y - y);
    }

    private double square(double v) {
        return v * v;
    }

    private boolean shouldCompareX(int depth) {
        return depth % 2 == 0;
    }

    public void print() {
        print(root);
    }

    private void print(Node node) {
        if (node == null) return;

        String left = node.left == null ? "null" : node.left.x + ", " + node.left.y;
        String right = node.right == null ? "null" : node.right.x + ", " + node.right.y;

        System.out.println("(" + node.x + ", " + node.y + ") -> L: (" + left + ") R: (" + right + ")");

        print(node.left);
        print(node.right);
    }
}