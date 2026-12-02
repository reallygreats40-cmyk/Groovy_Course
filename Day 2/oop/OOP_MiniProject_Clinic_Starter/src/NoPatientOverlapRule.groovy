// NoPatientOverlapRule.groovy
// STEP 5. A patient cannot be in two appointments at once.
class NoPatientOverlapRule implements BookingRule {
    // TODO 5.4: as NoClinicianOverlapRule, but compare patient NHS numbers and return
    //           "patient already has an appointment at that time (${clash id})"
    String check(Appointment candidate, List<Appointment> existing) {
        null
    }
}
