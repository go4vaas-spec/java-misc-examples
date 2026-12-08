package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/** HashSet, LinkedHashSet, TreeSet and set operations. */
public class SetExamples {
    public static void main(String[] args) {
        String[] input = {"Banana", "Apple", "Cherry", "Apple", "Date", "Banana"};

        Set<String> hash = new HashSet<>(Arrays.asList(input));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(input));
        TreeSet<String> tree = new TreeSet<>(Arrays.asList(input));

        System.out.println("Input          : " + Arrays.toString(input));
        System.out.println("HashSet        : " + hash + "   (no order guarantee)");
        System.out.println("LinkedHashSet  : " + linked + "   (insertion order)");
        System.out.println("TreeSet        : " + tree + "   (sorted)");
        System.out.println("TreeSet first/last : " + tree.first() + " / " + tree.last());
        System.out.println("TreeSet headSet(Cherry): " + tree.headSet("Cherry"));

        Set<Integer> a = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> b = new TreeSet<>(Arrays.asList(4, 5, 6, 7));

        Set<Integer> union = new TreeSet<>(a);
        union.addAll(b);
        Set<Integer> intersection = new TreeSet<>(a);
        intersection.retainAll(b);
        Set<Integer> difference = new TreeSet<>(a);
        difference.removeAll(b);

        System.out.println("A = " + a + ", B = " + b);
        System.out.println("Union          : " + union);
        System.out.println("Intersection   : " + intersection);
        System.out.println("Difference A-B : " + difference);
    }
}
