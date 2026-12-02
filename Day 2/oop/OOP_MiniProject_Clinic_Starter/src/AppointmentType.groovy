// AppointmentType.groovy
// STEP 1. The kinds of appointment the surgery offers, each with a CSV code,
// a length in minutes and a label for reports.
enum AppointmentType {
    GP_CONSULTATION('GP', 10, 'GP consultation'),
    MEDICATION_REVIEW('MED', 20, 'Medication review'),
    NURSE_REVIEW('NURSE', 15, 'Nurse review'),
    VACCINATION('VACC', 10, 'Vaccination'),
    BLOOD_TEST('BLOOD', 10, 'Blood test')

    final String code
    final int minutes
    final String label

    AppointmentType(String code, int minutes, String label) {
        this.code = code
        this.minutes = minutes
        this.label = label
    }

    // TODO 1.1: return the type whose code matches, ignoring case and spaces
    //           at either end, or null when there is no match (or code is null).
    //           Hint: values().find { ... } and code?.trim()?.toUpperCase()
    static AppointmentType fromCode(String code) {
        null
    }
}
