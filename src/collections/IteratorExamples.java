package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/** Iterator, ListIterator, and the fail-fast behaviour. */
public class IteratorExamples {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));

        // Safe removal while iterating
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();
        }
        System.out.println("After removing evens : " + nums);

        // ListIterator: modify in place and go backwards
        ListIterator<Integer> li = nums.listIterator();
        while (li.hasNext()) {
            int v = li.next();
            li.set(v * 10);
        }
        System.out.print("Backwards            : ");
        while (li.hasPrevious()) System.out.print(li.previous() + " ");
        System.out.println();

        // Fail-fast: modifying the list directly inside for-each
        try {
            for (Integer n : nums) {
                if (n == 10) nums.remove(n);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught               : ConcurrentModificationException (use Iterator.remove instead)");
        }

        // forEach with lambda
        System.out.print("forEach              : ");
        nums.forEach(n -> System.out.print(n + " "));
        System.out.println();
    }
}
