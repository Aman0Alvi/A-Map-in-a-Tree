package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TreeMapTest {
    @Test
    void basicInsertGetDelete() {
        TreeMap m = new TreeMap();
        m.insert("a", "1");
        m.insert("b", "2");
        m.insert("c", "3");

        assertEquals("1", m.get("a"));
        assertEquals("3", m.get("c"));
        assertEquals("",  m.get("zzz"));

        assertTrue(m.delete("b"));
        assertEquals("", m.get("b"));
        assertFalse(m.delete("b")); 
    }

    @Test
    void upsertOverwritesValue() {
        TreeMap m = new TreeMap();
        m.insert("k", "old");
        m.insert("k", "new");
        assertEquals("new", m.get("k"));
    }
}
