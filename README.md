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

## Streams (`src/streams`)

All stream examples share the sample data in `Employee.java`.

| Program | Covers |
|---|---|
| `StreamCreationExamples` | From collections/arrays, `Stream.of`, `IntStream.range`, `iterate`, `generate`, single-use rule |
| `IntermediateOperationsExamples` | `filter`, `map`, `flatMap`, `distinct`, `sorted`, `skip`, `limit`, `peek`, laziness |
| `TerminalOperationsExamples` | `forEach`, `count`, `min`/`max`, `reduce`, `anyMatch`/`allMatch`/`noneMatch`, `findFirst`, `toArray` |
| `CollectorsExamples` | `toMap`, `toCollection`, `groupingBy` + `counting`/`averaging`/`summing`/`maxBy`/`mapping`, `partitioningBy`, `summarizingDouble`, `collectingAndThen` |
| `PrimitiveStreamsExamples` | `IntStream`/`DoubleStream`, `sum`, `average`, `summaryStatistics`, primes, factorial |
| `OptionalExamples` | `orElse`, `orElseGet`, `orElseThrow`, `ifPresent`, `map`/`filter` on `Optional` |
| `StreamPracticeProblems` | 10 interview-style problems: second highest, duplicates, first unique char, Fibonacci, etc. |
| `ParallelStreamExamples` | `parallel()`, `forEach` vs `forEachOrdered`, shared-mutable-state pitfall |
| `RunAllStreams` | Runs all stream examples |

## Run

```bash
./run.sh                 # runs everything
./run.sh MapExamples     # runs one collections example
./run.sh streams.RunAllStreams        # runs all stream examples
./run.sh streams.CollectorsExamples   # runs one stream example
```

Or manually:

```bash
javac -d out src/collections/*.java src/streams/*.java
java -cp out collections.ListExamples
```
