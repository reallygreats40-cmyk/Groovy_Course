// GeneralPractitioner.groovy
// STEP 3. A GP provides GP consultations and medication reviews.
class GeneralPractitioner extends Clinician {
    // TODO 3.2: return [AppointmentType.GP_CONSULTATION, AppointmentType.MEDICATION_REVIEW] as Set
    Set<AppointmentType> getSkills() { [] as Set }

    String getRoleTitle() { 'GP' }
}
