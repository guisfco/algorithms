package com.guisfco

class KDTree:
  private val X_AXIS = 0
  private val Y_AXIS = 1

  private var root: Node = null

  def insert(x: Double, y: Double): Unit =
    root = insert(root, x, y, 0)

  private def insert(node: Node, x: Double, y: Double, depth: Int): Node =
    if node == null then
      return new Node(x, y)

    val compareX = shouldCompareX(depth)

    if compareX then
      if x < node.x then
        node.left = insert(node.left, x, y, depth + 1)
      else
        node.right = insert(node.right, x, y, depth + 1)
    else
      if y < node.y then
        node.left = insert(node.left, x, y, depth + 1)
      else
        node.right = insert(node.right, x, y, depth + 1)

    node

  def delete(x: Double, y: Double): Unit =
    root = delete(root, x, y, 0)

  private def delete(node: Node, x: Double, y: Double, depth: Int): Node =
    if node == null then
      return null

    val compareX = shouldCompareX(depth)

    if node.x == x && node.y == y then
      val currentDimension = if compareX then X_AXIS else Y_AXIS

      if node.right != null then
        val min = findMin(node.right, currentDimension, depth + 1)
        node.x = min.x
        node.y = min.y
        node.right = delete(node.right, min.x, min.y, depth + 1)
        return node

      if node.left != null then
        val min = findMin(node.left, currentDimension, depth + 1)
        node.x = min.x
        node.y = min.y
        node.right = delete(node.left, min.x, min.y, depth + 1)
        node.left = null
        return node

      return null

    if compareX then
      if x < node.x then
        node.left = delete(node.left, x, y, depth + 1)
      else
        node.right = delete(node.right, x, y, depth + 1)
    else
      if y < node.y then
        node.left = delete(node.left, x, y, depth + 1)
      else
        node.right = delete(node.right, x, y, depth + 1)

    node

  private def findMin(node: Node, targetDimension: Int, depth: Int): Node =
    if node == null then
      return null

    val currentDimension = depth % 2

    if currentDimension == targetDimension then
      if node.left == null then
        return node
      return findMin(node.left, targetDimension, depth + 1)

    val leftMin = findMin(node.left, targetDimension, depth + 1)
    val rightMin = findMin(node.right, targetDimension, depth + 1)

    minNode(node, leftMin, rightMin, targetDimension)

  private def minNode(currentNode: Node, leftMin: Node, rightMin: Node, dimension: Int): Node =
    var smallest = currentNode

    if leftMin != null && isSmallerByDimension(leftMin, smallest, dimension) then
      smallest = leftMin

    if rightMin != null && isSmallerByDimension(rightMin, smallest, dimension) then
      smallest = rightMin

    smallest

  private def isSmallerByDimension(firstNode: Node, secondNode: Node, dimension: Int): Boolean =
    if dimension == X_AXIS then
      firstNode.x < secondNode.x
    else
      firstNode.y < secondNode.y

  def contains(x: Double, y: Double): Boolean =
    contains(root, x, y, 0)

  private def contains(node: Node, x: Double, y: Double, depth: Int): Boolean =
    if node == null then
      return false

    if node.x == x && node.y == y then
      return true

    val compareX = shouldCompareX(depth)

    if compareX then
      if x < node.x then
        contains(node.left, x, y, depth + 1)
      else
        contains(node.right, x, y, depth + 1)
    else
      if y < node.y then
        contains(node.left, x, y, depth + 1)
      else
        contains(node.right, x, y, depth + 1)

  def nearest(x: Double, y: Double): Node =
    if root == null then
      return null

    val bestDistance = distance(root, x, y)
    nearest(root, x, y, 0, root, bestDistance)

  private def nearest(node: Node, x: Double, y: Double, depth: Int, currentBest: Node, bestDist: Double): Node =
    if node == null then
      return currentBest

    var best = currentBest
    var bestDistance = bestDist

    val nodeDistance = distance(node, x, y)
    if nodeDistance < bestDistance then
      best = node
      bestDistance = nodeDistance

    val compareX = shouldCompareX(depth)

    var goodSide: Node = null
    var badSide: Node = null

    if compareX then
      if x < node.x then
        goodSide = node.left
        badSide = node.right
      else
        goodSide = node.right
        badSide = node.left
    else
      if y < node.y then
        goodSide = node.left
        badSide = node.right
      else
        goodSide = node.right
        badSide = node.left

    best = nearest(goodSide, x, y, depth + 1, best, bestDistance)
    bestDistance = distance(best, x, y)

    val distanceToSplittingLine = if compareX then square(node.x - x) else square(node.y - y)

    if distanceToSplittingLine < bestDistance then
      best = nearest(badSide, x, y, depth + 1, best, bestDistance)

    best

  private def distance(node: Node, x: Double, y: Double): Double =
    square(node.x - x) + square(node.y - y)

  private def square(v: Double): Double =
    v * v

  private def shouldCompareX(depth: Int): Boolean =
    depth % 2 == 0

  def print(): Unit =
    print(root)

  private def print(node: Node): Unit =
    if node == null then return

    val leftStr = if node.left == null then "null" else s"${node.left.x}, ${node.left.y}"
    val rightStr = if node.right == null then "null" else s"${node.right.x}, ${node.right.y}"

    println(s"(${node.x}, ${node.y}) -> L: ($leftStr) R: ($rightStr)")

    print(node.left)
    print(node.right)
