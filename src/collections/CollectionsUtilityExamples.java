package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Handy static methods from java.util.Collections and Arrays. */
public class CollectionsUtilityExamples {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(5, 3, 9, 1, 7));
        System.out.println("Original        : " + list);
        System.out.println("max / min       : " + Collections.max(list) + " / " + Collections.min(list));

        Collections.sort(list);
        System.out.println("sort            : " + list);
        System.out.println("binarySearch(7) : index " + Collections.binarySearch(list, 7));

        Collections.reverse(list);
        System.out.println("reverse         : " + list);

        Collections.shuffle(list, new Random(42));
        System.out.println("shuffle(seed 42): " + list);

        Collections.swap(list, 0, list.size() - 1);
        System.out.println("swap first/last : " + list);

        List<String> letters = new ArrayList<>(Arrays.asList("a", "b", "a", "c", "a"));
        System.out.println("frequency(a)    : " + Collections.frequency(letters, "a"));
        System.out.println("nCopies(3, x)   : " + Collections.nCopies(3, "x"));

        List<String> readOnly = Collections.unmodifiableList(letters);
        try {
            readOnly.add("z");
        } catch (UnsupportedOperationException e) {
            System.out.println("unmodifiableList: add() throws UnsupportedOperationException");
        }

        List<String> synced = Collections.synchronizedList(new ArrayList<String>());
        synced.add("thread-safe");
        System.out.println("synchronizedList: " + synced);
        System.out.println("emptyList       : " + Collections.emptyList());
    }
}
