// Test01_Enums.groovy
// Step 1 tests: AppointmentType and AppointmentStatus.

// Each type knows its code, length and label
assert AppointmentType.GP_CONSULTATION.minutes == 10
assert AppointmentType.MEDICATION_REVIEW.minutes == 20
assert AppointmentType.VACCINATION.label == 'Vaccination'
assert AppointmentType.values().size() == 5

// fromCode() looks up a type from its CSV code, ignoring case and spaces
assert AppointmentType.fromCode('GP') == AppointmentType.GP_CONSULTATION
assert AppointmentType.fromCode(' blood ') == AppointmentType.BLOOD_TEST
assert AppointmentType.fromCode('XRAY') == null
assert AppointmentType.fromCode(null) == null

// Final statuses cannot change; the others can
assert !AppointmentStatus.BOOKED.isFinal
assert !AppointmentStatus.ARRIVED.isFinal
assert AppointmentStatus.values().findAll { it.isFinal } ==
       [AppointmentStatus.COMPLETED, AppointmentStatus.DID_NOT_ATTEND, AppointmentStatus.CANCELLED]

println 'Step 1 passed: enums'
