// AppointmentStatus.groovy
// STEP 1. The stages an appointment moves through. A final status cannot change.
enum AppointmentStatus {
    // TODO 1.2: COMPLETED, DID_NOT_ATTEND and CANCELLED are final. Change their
    //           argument from false to true.
    BOOKED(false), ARRIVED(false), COMPLETED(false), DID_NOT_ATTEND(false), CANCELLED(false)

    final boolean isFinal

    AppointmentStatus(boolean isFinal) { this.isFinal = isFinal }
}
