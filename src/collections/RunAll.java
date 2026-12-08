package collections;

/** Runs every example in sequence. */
public class RunAll {
    public static void main(String[] args) {
        section("List");                 ListExamples.main(args);
        section("Set");                  SetExamples.main(args);
        section("Map");                  MapExamples.main(args);
        section("Queue / Deque");        QueueDequeExamples.main(args);
        section("Sorting / Comparator"); SortingComparatorExamples.main(args);
        section("Iterator");             IteratorExamples.main(args);
        section("Collections utility");  CollectionsUtilityExamples.main(args);
        section("Streams");              StreamCollectionExamples.main(args);
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
