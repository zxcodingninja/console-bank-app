package streams;

import java.util.List;

public class StreamOperations {
    static List<String> veggies = List.of(
            "spinach",
            "cabbage",
            "peas",
            "green beans",
            "brussel sprouts",
            "carrots"
    );

    static void main(String[] args) {
//        anyMatchDemo();
//        allMatchDemo();
//        filterDemo();

//        mapDemo();
        reduceDemo();
        intReduceDemo();
    }

    public static void anyMatchDemo() {
        boolean anyMatches = veggies.stream().anyMatch(v -> v.contains(" ")); //terminal operation
        System.out.println(anyMatches);
    }

    public static void allMatchDemo() {
        boolean allMatches = veggies.stream().allMatch(v -> v.contains("s"));
        System.out.println(allMatches);
    }


    public static void filterDemo() {
        veggies.stream()
                .filter(v -> v.startsWith("c"))
                .forEach(System.out::println);

    }

    public static void mapDemo() {
        veggies.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }

    public static void reduceDemo() {
        System.out.println(veggies.stream()
                .sorted()
                .reduce("", (a, b) -> a + " $ " + b));

    }

    public static void intReduceDemo() {
        List<Integer> numbers = List.of(2, 4 ,6,8,10);
        System.out.println(numbers.stream().reduce(0, (a,b) -> a+b));
    }


}
