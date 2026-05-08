package com.guisfco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KDTreeTest {

    @Test
    void shouldInsertAndFindPoints() {
        var tree = new KDTree();

        tree.insert(3, 6);
        tree.insert(17, 15);
        tree.insert(13, 15);
        tree.insert(6, 12);

        assertTrue(tree.contains(3, 6));
        assertTrue(tree.contains(17, 15));
        assertTrue(tree.contains(6, 12));
        assertFalse(tree.contains(10, 10));
    }

    @Test
    void shouldReturnFalseWhenTreeIsEmpty() {
        var tree = new KDTree();
        assertFalse(tree.contains(1, 1));
    }

    @Test
    void shouldHandleSingleNodeTree() {
        var tree = new KDTree();

        tree.insert(5, 5);

        assertTrue(tree.contains(5, 5));
        assertFalse(tree.contains(5, 6));
    }

    @Test
    void shouldInsertOnBothSidesCorrectly() {
        var tree = new KDTree();

        tree.insert(10, 10);
        tree.insert(5, 20);   // left (x < 10)
        tree.insert(15, 5);   // right (x > 10)

        assertTrue(tree.contains(5, 20));
        assertTrue(tree.contains(15, 5));
    }

    @Test
    void shouldHandleSameAxisValues() {
        var tree = new KDTree();

        tree.insert(10, 10);
        tree.insert(10, 20); // same x
        tree.insert(10, 5);  // same x

        assertTrue(tree.contains(10, 10));
        assertTrue(tree.contains(10, 20));
        assertTrue(tree.contains(10, 5));
    }

    @Test
    void shouldHandleDuplicatePoints() {
        var tree = new KDTree();

        tree.insert(7, 7);
        tree.insert(7, 7);

        assertTrue(tree.contains(7, 7));
    }

    @Test
    void shouldHandleDeepTree() {
        var tree = new KDTree();

        tree.insert(3, 6);
        tree.insert(17, 15);
        tree.insert(13, 15);
        tree.insert(6, 12);
        tree.insert(9, 1);
        tree.insert(2, 7);
        tree.insert(10, 19);

        assertTrue(tree.contains(10, 19));
        assertTrue(tree.contains(2, 7));
        assertFalse(tree.contains(8, 8));
    }

    @Test
    void shouldFindPointsRegardlessOfInsertionOrder() {
        var tree = new KDTree();

        tree.insert(10, 19);
        tree.insert(2, 7);
        tree.insert(3, 6);
        tree.insert(17, 15);

        assertTrue(tree.contains(3, 6));
        assertTrue(tree.contains(17, 15));
    }

    @Test
    void shouldFindNearestSimpleCase() {
        var tree = new KDTree();

        tree.insert(2, 3);
        tree.insert(1, 5);
        tree.insert(4, 2);
        tree.insert(5, 5); // ensures unique nearest

        var nearest = tree.nearest(3, 3);

        assertNotNull(nearest);
        assertEquals(2, nearest.x);
        assertEquals(3, nearest.y);
    }

    @Test
    void shouldHandleEquallyClosePoints() {
        var tree = new KDTree();

        tree.insert(2, 3);
        tree.insert(3, 4);

        var nearest = tree.nearest(3, 3);

        assertNotNull(nearest);

        boolean isOption1 = nearest.x == 2 && nearest.y == 3;
        boolean isOption2 = nearest.x == 3 && nearest.y == 4;

        assertTrue(isOption1 || isOption2);
    }

    @Test
    void shouldReturnExactMatchWhenSearchingNearest() {
        var tree = new KDTree();

        tree.insert(5, 5);
        tree.insert(2, 2);

        var nearest = tree.nearest(5, 5);

        assertEquals(5, nearest.x);
        assertEquals(5, nearest.y);
    }

    @Test
    void shouldHandleNearestWithSingleNode() {
        var tree = new KDTree();

        tree.insert(10, 10);

        var nearest = tree.nearest(0, 0);

        assertEquals(10, nearest.x);
        assertEquals(10, nearest.y);
    }

    @Test
    void shouldHandleNegativeCoordinatesInNearest() {
        var tree = new KDTree();

        tree.insert(-5, -5);
        tree.insert(-2, -1);
        tree.insert(3, 3);

        var nearest = tree.nearest(-3, -2);

        assertEquals(-2, nearest.x);
        assertEquals(-1, nearest.y);
    }

    @Test
    void shouldChooseCloserPointEvenIfAxisSuggestsOtherwise() {
        var tree = new KDTree();

        tree.insert(3, 0);
        tree.insert(2, 2); // actually closer
        tree.insert(10, 10);

        var nearest = tree.nearest(0, 0);

        assertEquals(2, nearest.x);
        assertEquals(2, nearest.y);
    }

    @Test
    void shouldReturnNullWhenNearestOnEmptyTree() {
        var tree = new KDTree();

        var nearest = tree.nearest(1, 1);

        assertNull(nearest);
    }

    @Test
    void shouldHandlePointsOnSameLine() {
        var tree = new KDTree();

        tree.insert(1, 1);
        tree.insert(2, 1);
        tree.insert(3, 1);

        var nearest = tree.nearest(2.2, 1);

        assertEquals(2, nearest.x);
        assertEquals(1, nearest.y);
    }

    @Test
    void shouldDeleteLeafNode() {
        var tree = new KDTree();

        tree.insert(10, 10);
        tree.insert(5, 5);
        tree.insert(15, 15);

        tree.delete(5, 5);

        assertFalse(tree.contains(5, 5));
        assertTrue(tree.contains(10, 10));
        assertTrue(tree.contains(15, 15));
    }

    @Test
    void shouldDeleteRootNode() {
        var tree = new KDTree();

        tree.insert(10, 10);
        tree.insert(5, 5);
        tree.insert(15, 15);

        tree.delete(10, 10);

        assertFalse(tree.contains(10, 10));
        assertTrue(tree.contains(5, 5));
        assertTrue(tree.contains(15, 15));
    }

    @Test
    void shouldDeleteNodeWithRightSubtree() {
        var tree = new KDTree();

        tree.insert(30, 40);
        tree.insert(20, 30);
        tree.insert(40, 50);
        tree.insert(35, 45);

        tree.delete(30, 40);

        assertFalse(tree.contains(30, 40));

        assertTrue(tree.contains(20, 30));
        assertTrue(tree.contains(40, 50));
        assertTrue(tree.contains(35, 45));
    }

    @Test
    void shouldDeleteNodeWithOnlyLeftSubtree() {
        var tree = new KDTree();

        tree.insert(10, 10);
        tree.insert(5, 5);
        tree.insert(2, 2);

        tree.delete(5, 5);

        assertFalse(tree.contains(5, 5));

        assertTrue(tree.contains(10, 10));
        assertTrue(tree.contains(2, 2));
    }

    @Test
    void shouldHandleDeleteOnEmptyTree() {
        var tree = new KDTree();

        tree.delete(10, 10);

        assertFalse(tree.contains(10, 10));
    }

    @Test
    void shouldIgnoreDeleteOfNonExistingPoint() {
        var tree = new KDTree();

        tree.insert(1, 1);
        tree.insert(2, 2);

        tree.delete(99, 99);

        assertTrue(tree.contains(1, 1));
        assertTrue(tree.contains(2, 2));
    }

    @Test
    void shouldDeleteSingleNodeTree() {
        var tree = new KDTree();

        tree.insert(5, 5);

        tree.delete(5, 5);

        assertFalse(tree.contains(5, 5));
    }

    @Test
    void shouldDeleteOnlyOneDuplicatePoint() {
        var tree = new KDTree();

        tree.insert(7, 7);
        tree.insert(7, 7);

        tree.delete(7, 7);

        assertTrue(tree.contains(7, 7));
    }

    @Test
    void shouldStillFindNearestAfterDeletion() {
        var tree = new KDTree();

        tree.insert(2, 3);
        tree.insert(4, 2);
        tree.insert(5, 5);

        tree.delete(2, 3);

        var nearest = tree.nearest(3, 3);

        assertEquals(4, nearest.x);
        assertEquals(2, nearest.y);
    }
}