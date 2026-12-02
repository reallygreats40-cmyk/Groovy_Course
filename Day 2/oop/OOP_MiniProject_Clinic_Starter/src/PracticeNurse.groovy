// PracticeNurse.groovy
// STEP 3. A practice nurse provides nurse reviews, vaccinations and blood tests.
class PracticeNurse extends Clinician {
    // TODO 3.3: return the three skills as a Set
    Set<AppointmentType> getSkills() { [] as Set }

    // TODO 3.4: return 'Practice nurse'
    String getRoleTitle() { '' }
}
