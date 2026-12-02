// Appointment.groovy
// STEP 4. One booked slot. Its status can only change through the methods
// below, which enforce the allowed moves.
import java.time.LocalDateTime

class Appointment implements AuditTrail {
    final String id
    final Patient patient
    final Clinician clinician
    final AppointmentType type
    final LocalDateTime start
    private AppointmentStatus status = AppointmentStatus.BOOKED

    Appointment(String id, Patient patient, Clinician clinician, AppointmentType type, LocalDateTime start) {
        this.id = id
        this.patient = patient
        this.clinician = clinician
        this.type = type
        this.start = start
    }

    AppointmentStatus getStatus() { status }

    // TODO 4.1: stop code from setting the status directly: throw
    //           new UnsupportedOperationException('use arrive(), complete(), markDidNotAttend() or cancel()')
    void setStatus(AppointmentStatus s) { }

    // TODO 4.2: the end time is the start plus the type's minutes
    //           Hint: start.plusMinutes(...)
    LocalDateTime getEnd() { start }

    // TODO 4.3: two appointments overlap when each starts before the other ends
    //           Hint: start.isBefore(other.end) && other.start.isBefore(end)
    boolean overlaps(Appointment other) { false }

    // TODO 4.4: call moveTo() with the target status and the list of statuses
    //           it may come FROM:
    //             arrive()           BOOKED   -> ARRIVED
    //             complete()         ARRIVED  -> COMPLETED
    //             markDidNotAttend() BOOKED   -> DID_NOT_ATTEND
    //             cancel(reason)     BOOKED   -> CANCELLED, then audit("reason: ${reason}".toString())
    void arrive() { }
    void complete() { }
    void markDidNotAttend() { }
    void cancel(String reason) { }

    // TODO 4.5: if the current status is not in allowedFrom, throw
    //           new IllegalStateException("${id}: cannot move from ${status} to ${target}")
    //           Otherwise audit("${status} -> ${target}".toString()) and set status = target
    private void moveTo(AppointmentStatus target, List<AppointmentStatus> allowedFrom) {
    }

    String toString() {
        "${id} ${start.toLocalTime()} ${type.label} with ${clinician.name} for ${patient.fullName} [${status}]"
    }
}
