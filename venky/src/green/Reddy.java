package green;

import java.util.HashSet;

public class Reddy {
    public static void main(String[] args) {
        HashSet<String> fruits = new HashSet<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple"); // Duplicate, won't be added

        // Displaying the HashSet
        System.out.println("Fruits: " + fruits);

        // Checking for an element
        if (fruits.contains("Banana")) {
            System.out.println("Banana is in the set.");
        }

        // Removing an element
        fruits.remove("Orange");
        fruits.add(" ");

        // Iterating over the HashSet
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        
    }
}
