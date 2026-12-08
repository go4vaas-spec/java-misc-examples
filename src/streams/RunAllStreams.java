package streams;

/** Runs every stream example in sequence. */
public class RunAllStreams {
    public static void main(String[] args) {
        section("Creating streams");        StreamCreationExamples.main(args);
        section("Intermediate operations"); IntermediateOperationsExamples.main(args);
        section("Terminal operations");     TerminalOperationsExamples.main(args);
        section("Collectors");              CollectorsExamples.main(args);
        section("Primitive streams");       PrimitiveStreamsExamples.main(args);
        section("Optional");                OptionalExamples.main(args);
        section("Practice problems");       StreamPracticeProblems.main(args);
        section("Parallel streams");        ParallelStreamExamples.main(args);
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
