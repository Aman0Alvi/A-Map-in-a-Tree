package org.example;

public class App {
    public static void main(String[] args) {
        TreeMap map = new TreeMap();
        map.insert("keyOne", "valueOne");
        map.insert("keyTwo", "valueTwo");
        map.insert("keyThree", "valueThree");

        System.out.println(map.get("keyOne"));   
        System.out.println(map.get("keyThree")); 
        System.out.println(map.get("missing"));

        System.out.println(map.delete("keyOne")); 
        System.out.println(map.get("keyOne")); 
    }
}
