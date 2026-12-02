// BookingRefusedException.groovy
// Thrown when one or more booking rules fail. It carries every problem.
class BookingRefusedException extends RuntimeException {
    final List<String> problems

    BookingRefusedException(String id, List<String> problems) {
        super("${id} refused: ${problems.join('; ')}".toString())
        this.problems = problems
    }
}
