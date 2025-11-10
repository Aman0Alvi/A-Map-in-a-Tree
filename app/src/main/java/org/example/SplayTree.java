package org.example;

public class SplayTree<T extends Comparable<T>> {
    private static final class Node<T> {
        T data;
        Node<T> left, right;
        Node(T d) { data = d; }
    }

    private Node<T> root;

    private Node<T> rotateRight(Node<T> x) {
        Node<T> y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    private Node<T> rotateLeft(Node<T> x) {
        Node<T> y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    private Node<T> splay(Node<T> h, T key) {
        if (h == null) return null;

        int cmp1 = key.compareTo(h.data);
        if (cmp1 < 0) {
            if (h.left == null) return h;
            int cmp2 = key.compareTo(h.left.data);
            if (cmp2 < 0) {
                h.left.left = splay(h.left.left, key);
                h = rotateRight(h);
            } else if (cmp2 > 0) { 
                h.left.right = splay(h.left.right, key);
                if (h.left.right != null) h.left = rotateLeft(h.left);
            }
            return (h.left == null) ? h : rotateRight(h);
        } else if (cmp1 > 0) {
            if (h.right == null) return h;
            int cmp2 = key.compareTo(h.right.data);
            if (cmp2 > 0) {   
                h.right.right = splay(h.right.right, key);
                h = rotateLeft(h);
            } else if (cmp2 < 0) {  
                h.right.left = splay(h.right.left, key);
                if (h.right.left != null) h.right = rotateRight(h.right);
            }
            return (h.right == null) ? h : rotateLeft(h);
        } else {
            return h; 
        }
    }

    public void insert(T item) {
        if (root == null) { root = new Node<>(item); return; }
        root = splay(root, item);
        int cmp = item.compareTo(root.data);
        if (cmp < 0) {
            Node<T> n = new Node<>(item);
            n.left = root.left;
            n.right = root;
            root.left = null;
            root = n;
        } else if (cmp > 0) {
            Node<T> n = new Node<>(item);
            n.right = root.right;
            n.left = root;
            root.right = null;
            root = n;
        } else {
            root.data = item;
        }
    }

    public T find(T item) {
        if (root == null) return null;
        root = splay(root, item);
        return (root.data.compareTo(item) == 0) ? root.data : null;
    }

    public boolean delete(T item) {
        if (root == null) return false;
        root = splay(root, item);
        if (root.data.compareTo(item) != 0) return false;

        if (root.left == null) {
            root = root.right;
        } else {
            Node<T> right = root.right;
            Node<T> left = root.left;
            root.left = root.right = null;

            left = splay(left, item);
            left.right = right;
            root = left;
        }
        return true;
    }

    T peekRoot() { return root == null ? null : root.data; } // 4 da tests
}
