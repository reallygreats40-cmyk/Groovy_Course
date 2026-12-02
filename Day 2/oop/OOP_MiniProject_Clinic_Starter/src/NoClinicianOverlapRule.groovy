// NoClinicianOverlapRule.groovy
// STEP 5. A clinician cannot see two patients at once.
class NoClinicianOverlapRule implements BookingRule {
    // TODO 5.3: find an existing appointment with the same clinician id that
    //           overlaps the candidate. If there is one, return
    //           "${clinician name} is already booked (${clash id})", otherwise null.
    String check(Appointment candidate, List<Appointment> existing) {
        null
    }
}
