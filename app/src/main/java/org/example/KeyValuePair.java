package org.example;

import java.util.Objects;

public class KeyValuePair implements Comparable<KeyValuePair> {
    private String key;
    private String value;

    public KeyValuePair(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String key() { return key; }
    public String value() { return value; }
    public void setValue(String v) { this.value = v; }

    @Override
    public int compareTo(KeyValuePair other) {
        if (other == null) return 1;
        return this.key.compareTo(other.key);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof KeyValuePair)) return false;
        return Objects.equals(this.key, ((KeyValuePair) o).key);
    }

    @Override
    public int hashCode() { return Objects.hashCode(key); }

    @Override
    public String toString() { return key + "=" + value; }
}
