// Clinician.groovy
// STEP 3. The general idea of a clinician. Each subclass says which
// appointment types it is qualified to provide.
abstract class Clinician {
    String id
    String name

    abstract Set<AppointmentType> getSkills()   // each subclass supplies its own
    abstract String getRoleTitle()

    // TODO 3.1: return true when type is one of this clinician's skills
    boolean canPerform(AppointmentType type) { false }

    String toString() { "${name} (${roleTitle})" }
}
