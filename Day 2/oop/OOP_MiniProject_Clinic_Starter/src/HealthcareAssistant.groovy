// HealthcareAssistant.groovy
// STEP 3. A healthcare assistant provides blood tests only.
// TODO 3.5: complete this class in the same way as PracticeNurse.
//           Its role title is 'Healthcare assistant'.
class HealthcareAssistant extends Clinician {
    Set<AppointmentType> getSkills() { [] as Set }
    String getRoleTitle() { '' }
}
