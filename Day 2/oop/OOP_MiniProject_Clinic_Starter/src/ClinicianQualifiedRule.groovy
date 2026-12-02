// ClinicianQualifiedRule.groovy
// STEP 5. Refuse a booking when the clinician cannot provide the appointment type.
class ClinicianQualifiedRule implements BookingRule {
    // TODO 5.1: return null when candidate.clinician.canPerform(candidate.type),
    //           otherwise "${roleTitle} cannot provide a ${type label}"
    //           e.g. 'Healthcare assistant cannot provide a GP consultation'
    //           (end the GString with .toString())
    String check(Appointment candidate, List<Appointment> existing) {
        null
    }
}
