# Java Collections Examples

Small, standalone Java programs (Java 8+, no dependencies) that demonstrate the Java Collections Framework.

| Program | Covers |
|---|---|
| `ListExamples` | `ArrayList`, `LinkedList`, add/get/set/remove, `subList`, `removeIf` |
| `SetExamples` | `HashSet`, `LinkedHashSet`, `TreeSet`, union / intersection / difference |
| `MapExamples` | `HashMap`, `LinkedHashMap`, `TreeMap`, `merge`, `computeIfAbsent`, word count |
| `QueueDequeExamples` | `Queue` (FIFO), `ArrayDeque` as stack, `PriorityQueue` min/max heap |
| `SortingComparatorExamples` | `Comparable` vs `Comparator`, chained comparators |
| `IteratorExamples` | `Iterator.remove`, `ListIterator`, fail-fast `ConcurrentModificationException` |
| `CollectionsUtilityExamples` | `Collections.sort/reverse/shuffle/frequency/unmodifiableList/...` |
| `StreamCollectionExamples` | Streams: `filter`, `map`, `groupingBy`, `partitioningBy`, `joining` |
| `RunAll` | Runs all of the above |

## Run

```bash
./run.sh                 # runs everything
./run.sh MapExamples     # runs one example
```

Or manually:

```bash
javac -d out src/collections/*.java
java -cp out collections.ListExamples
```
