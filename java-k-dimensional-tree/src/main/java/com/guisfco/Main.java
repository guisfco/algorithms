package com.guisfco;

public class Main {
    static void main() {
        var tree = new KDTree();

        tree.insert(3, 6);
        tree.insert(17, 15);
        tree.insert(13, 15);
        tree.insert(6, 12);

        tree.print();
    }
}
