package com.guisfco;

public class KDTree {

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