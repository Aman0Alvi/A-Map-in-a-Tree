package org.example;

public class TreeMap {
    private final SplayTree<KeyValuePair> tree = new SplayTree<>();

    public void insert(String key, String value) {
        tree.insert(new KeyValuePair(key, value));
    }

    public String get(String key) {
        KeyValuePair found = tree.find(new KeyValuePair(key, ""));
        return (found == null) ? "" : found.value();
    }

    public boolean delete(String key) {
        return tree.delete(new KeyValuePair(key, ""));
    }
}
