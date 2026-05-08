package com.guisfco

class KDTreeTest extends munit.FunSuite:

  test("should insert and find points") {
    val tree = new KDTree()

    tree.insert(3, 6)
    tree.insert(17, 15)
    tree.insert(13, 15)
    tree.insert(6, 12)

    assert(tree.contains(3, 6))
    assert(tree.contains(17, 15))
    assert(tree.contains(6, 12))
    assert(!tree.contains(10, 10))
  }

  test("should return false when tree is empty") {
    val tree = new KDTree()
    assert(!tree.contains(1, 1))
  }

  test("should handle single node tree") {
    val tree = new KDTree()

    tree.insert(5, 5)

    assert(tree.contains(5, 5))
    assert(!tree.contains(5, 6))
  }

  test("should insert on both sides correctly") {
    val tree = new KDTree()

    tree.insert(10, 10)
    tree.insert(5, 20)   // left (x < 10)
    tree.insert(15, 5)   // right (x > 10)

    assert(tree.contains(5, 20))
    assert(tree.contains(15, 5))
  }

  test("should handle same axis values") {
    val tree = new KDTree()

    tree.insert(10, 10)
    tree.insert(10, 20) // same x
    tree.insert(10, 5)  // same x

    assert(tree.contains(10, 10))
    assert(tree.contains(10, 20))
    assert(tree.contains(10, 5))
  }

  test("should handle duplicate points") {
    val tree = new KDTree()

    tree.insert(7, 7)
    tree.insert(7, 7)

    assert(tree.contains(7, 7))
  }

  test("should handle deep tree") {
    val tree = new KDTree()

    tree.insert(3, 6)
    tree.insert(17, 15)
    tree.insert(13, 15)
    tree.insert(6, 12)
    tree.insert(9, 1)
    tree.insert(2, 7)
    tree.insert(10, 19)

    assert(tree.contains(10, 19))
    assert(tree.contains(2, 7))
    assert(!tree.contains(8, 8))
  }

  test("should find points regardless of insertion order") {
    val tree = new KDTree()

    tree.insert(10, 19)
    tree.insert(2, 7)
    tree.insert(3, 6)
    tree.insert(17, 15)

    assert(tree.contains(3, 6))
    assert(tree.contains(17, 15))
  }

  test("should find nearest simple case") {
    val tree = new KDTree()

    tree.insert(2, 3)
    tree.insert(1, 5)
    tree.insert(4, 2)
    tree.insert(5, 5) // ensures unique nearest

    val nearest = tree.nearest(3, 3)

    assert(nearest != null)
    assertEquals(nearest.x, 2.0)
    assertEquals(nearest.y, 3.0)
  }

  test("should handle equally close points") {
    val tree = new KDTree()

    tree.insert(2, 3)
    tree.insert(3, 4)

    val nearest = tree.nearest(3, 3)

    assert(nearest != null)

    val isOption1 = nearest.x == 2 && nearest.y == 3
    val isOption2 = nearest.x == 3 && nearest.y == 4

    assert(isOption1 || isOption2)
  }

  test("should return exact match when searching nearest") {
    val tree = new KDTree()

    tree.insert(5, 5)
    tree.insert(2, 2)

    val nearest = tree.nearest(5, 5)

    assertEquals(nearest.x, 5.0)
    assertEquals(nearest.y, 5.0)
  }

  test("should handle nearest with single node") {
    val tree = new KDTree()

    tree.insert(10, 10)

    val nearest = tree.nearest(0, 0)

    assertEquals(nearest.x, 10.0)
    assertEquals(nearest.y, 10.0)
  }

  test("should handle negative coordinates in nearest") {
    val tree = new KDTree()

    tree.insert(-5, -5)
    tree.insert(-2, -1)
    tree.insert(3, 3)

    val nearest = tree.nearest(-3, -2)

    assertEquals(nearest.x, -2.0)
    assertEquals(nearest.y, -1.0)
  }

  test("should choose closer point even if axis suggests otherwise") {
    val tree = new KDTree()

    tree.insert(3, 0)
    tree.insert(2, 2) // actually closer
    tree.insert(10, 10)

    val nearest = tree.nearest(0, 0)

    assertEquals(nearest.x, 2.0)
    assertEquals(nearest.y, 2.0)
  }

  test("should return null when nearest on empty tree") {
    val tree = new KDTree()

    val nearest = tree.nearest(1, 1)

    assert(nearest == null)
  }

  test("should handle points on same line") {
    val tree = new KDTree()

    tree.insert(1, 1)
    tree.insert(2, 1)
    tree.insert(3, 1)

    val nearest = tree.nearest(2.2, 1)

    assertEquals(nearest.x, 2.0)
    assertEquals(nearest.y, 1.0)
  }

  test("should delete leaf node") {
    val tree = new KDTree()

    tree.insert(10, 10)
    tree.insert(5, 5)
    tree.insert(15, 15)

    tree.delete(5, 5)

    assert(!tree.contains(5, 5))
    assert(tree.contains(10, 10))
    assert(tree.contains(15, 15))
  }

  test("should delete root node") {
    val tree = new KDTree()

    tree.insert(10, 10)
    tree.insert(5, 5)
    tree.insert(15, 15)

    tree.delete(10, 10)

    assert(!tree.contains(10, 10))
    assert(tree.contains(5, 5))
    assert(tree.contains(15, 15))
  }

  test("should delete node with right subtree") {
    val tree = new KDTree()

    tree.insert(30, 40)
    tree.insert(20, 30)
    tree.insert(40, 50)
    tree.insert(35, 45)

    tree.delete(30, 40)

    assert(!tree.contains(30, 40))

    assert(tree.contains(20, 30))
    assert(tree.contains(40, 50))
    assert(tree.contains(35, 45))
  }

  test("should delete node with only left subtree") {
    val tree = new KDTree()

    tree.insert(10, 10)
    tree.insert(5, 5)
    tree.insert(2, 2)

    tree.delete(5, 5)

    assert(!tree.contains(5, 5))

    assert(tree.contains(10, 10))
    assert(tree.contains(2, 2))
  }

  test("should handle delete on empty tree") {
    val tree = new KDTree()

    tree.delete(10, 10)

    assert(!tree.contains(10, 10))
  }

  test("should ignore delete of non existing point") {
    val tree = new KDTree()

    tree.insert(1, 1)
    tree.insert(2, 2)

    tree.delete(99, 99)

    assert(tree.contains(1, 1))
    assert(tree.contains(2, 2))
  }

  test("should delete single node tree") {
    val tree = new KDTree()

    tree.insert(5, 5)

    tree.delete(5, 5)

    assert(!tree.contains(5, 5))
  }

  test("should delete only one duplicate point") {
    val tree = new KDTree()

    tree.insert(7, 7)
    tree.insert(7, 7)

    tree.delete(7, 7)

    assert(tree.contains(7, 7))
  }

  test("should still find nearest after deletion") {
    val tree = new KDTree()

    tree.insert(2, 3)
    tree.insert(4, 2)
    tree.insert(5, 5)

    tree.delete(2, 3)

    val nearest = tree.nearest(3, 3)

    assertEquals(nearest.x, 4.0)
    assertEquals(nearest.y, 2.0)
  }
