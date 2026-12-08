package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/** ArrayList vs LinkedList: add, get, remove, search, sublist. */
public class ListExamples {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry"));
        fruits.add("Date");
        fruits.add(1, "Avocado");               // insert at index
        System.out.println("ArrayList      : " + fruits);
        System.out.println("get(2)         : " + fruits.get(2));
        System.out.println("indexOf Cherry : " + fruits.indexOf("Cherry"));
        System.out.println("contains Kiwi  : " + fruits.contains("Kiwi"));

        fruits.set(0, "Apricot");               // replace
        fruits.remove("Banana");                // remove by value
        fruits.remove(0);                       // remove by index
        System.out.println("After edits    : " + fruits);
        System.out.println("subList(0,2)   : " + fruits.subList(0, 2));

        LinkedList<Integer> numbers = new LinkedList<>(Arrays.asList(10, 20, 30));
        numbers.addFirst(5);
        numbers.addLast(40);
        System.out.println("LinkedList     : " + numbers);
        System.out.println("removeFirst    : " + numbers.removeFirst() + " -> " + numbers);

        // removeIf (Java 8)
        numbers.removeIf(n -> n > 25);
        System.out.println("removeIf(>25)  : " + numbers);
    }
}
