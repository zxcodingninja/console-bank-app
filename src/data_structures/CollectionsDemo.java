package data_structures;

import java.util.HashSet;
import java.util.Set;

public class CollectionsDemo {
     static void main(String[] args) {
        setDemo();
    }
    public static void setDemo() {
        Set fruits = new HashSet();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("lemon");
        fruits.add("apple");

        System.out.println(fruits);
        System.out.println("Contains lemon? " + fruits.contains("lemon"));

        fruits.remove("banana");
        System.out.println(fruits);
        System.out.println("Size: " + fruits.size());

        Set moreFruit = Set.of("pear", "raisin", "cherry");
//        moreFruit.add("cranberry");
        System.out.println(moreFruit);
    }
}
