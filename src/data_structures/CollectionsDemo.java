package data_structures;

import java.util.*;

public class CollectionsDemo {
    static void main(String[] args) {
        //      setDemo();
        listDemo();
//     queueDemo();
//        mapDemo();
    }

    public static void setDemo() {
        Set fruits = new HashSet();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("lemon");
        fruits.add("apple");


        var i = fruits.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

//        System.out.println(fruits);
//        System.out.println("Contains lemon? " + fruits.contains("lemon"));
//
//        fruits.remove("banana");
//        System.out.println(fruits);
//        System.out.println("Size: " + fruits.size());
//
//        Set moreFruit = Set.of("pear", "raisin", "cherry");
//        moreFruit.add("cranberry");
//        System.out.println(moreFruit);
    }

    public static void listDemo() {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Lemon");
        fruits.add("Banana");
        fruits.add("Orange");

        fruits.set(3, "Grape");
        fruits.add("Lemon");


        fruits.forEach(f -> System.out.println(f));

        fruits.forEach(System.out::println); // alternative - method reference


        fruits.forEach(f -> {
            f = "fruit: " + f;
            System.out.println(f);
        });

//        for (String fruit : fruits) {
//            System.out.println(fruit);
//        }

//        fruits.remove(fruits.size() - 1);
//
//        fruits.remove("Lemon");
//        System.out.println(fruits);
//        System.out.println("Index 2: " + fruits.get(2));
//
//        System.out.println(fruits.indexOf("Banana"));
//
//
//        List moreFruit = List.of("cherry", "plum"); //immutable


    }

    public static void queueDemo() {
        Queue fruits = new LinkedList();
        fruits.add("Apple");
        fruits.add("Lemon");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Lemon");

        var removed = fruits.remove();
        System.out.println(fruits);

        System.out.println(removed);
        System.out.println("Head of queue: " + fruits.peek());
    }


    public static void mapDemo() {
        Map<String, Integer> fruitCalories = new HashMap<>();
        fruitCalories.put("orange", 77);
        fruitCalories.put("apple", 55);
        fruitCalories.put("banana", 33);
        fruitCalories.put("grape", 122);
        fruitCalories.putIfAbsent("lemon", 20);
        fruitCalories.remove("lemon");


        fruitCalories.forEach((f, c) -> {
            System.out.println(f + " has " + c + " calories");
        });


//        for (Map.Entry calorieInfo : fruitCalories.entrySet()) {
//            System.out.println(calorieInfo.getKey() + ": " + calorieInfo.getValue());
//
//
//        }

//        System.out.println(fruitCalories);
//
//        Set mapEntries = fruitCalories.entrySet();
//        var i = mapEntries.iterator();
//
//        while (i.hasNext()) {
//            Map.Entry entry = (Map.Entry) i.next();
//            System.out.println(entry.getKey());
//            System.out.println(entry.getValue());
//        }
//
//        System.out.println("banana calories: " + fruitCalories.get("banana"));
//        System.out.println("contains grapes ? : " + fruitCalories.containsKey("grapes"));
//
//        Map immutableFruitCalories = Map.of(
//                "apple", 95,
//                "lemon", 20,
//                "grapes", 122
//        );
    }


}
