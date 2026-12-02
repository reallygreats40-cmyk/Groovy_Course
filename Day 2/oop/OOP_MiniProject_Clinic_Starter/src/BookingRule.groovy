// BookingRule.groovy
// The contract for a booking rule: return null when the booking is
// acceptable, or a message explaining the problem.
interface BookingRule {
    String check(Appointment candidate, List<Appointment> existing)
}
