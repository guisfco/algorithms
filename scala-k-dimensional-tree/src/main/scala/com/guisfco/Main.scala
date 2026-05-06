package com.guisfco

@main def run(): Unit =
  val tree = new KDTree()

  tree.insert(3, 6)
  tree.insert(17, 15)
  tree.insert(13, 15)
  tree.insert(6, 12)

  tree.print()
