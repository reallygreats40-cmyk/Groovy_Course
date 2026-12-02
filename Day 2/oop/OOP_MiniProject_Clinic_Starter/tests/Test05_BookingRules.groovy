// Test05_BookingRules.groovy
// Step 5 tests: each BookingRule on its own.
import java.time.LocalDate
import java.time.LocalDateTime

def p1 = new Patient('9995260182', 'Amara', 'Okafor', LocalDate.of(1958, 3, 14), 'WV1 4LY')
def p2 = new Patient('9991590838', 'Thomas', 'Bennett', LocalDate.of(1990, 7, 2), 'WV3 9QS')
def gp = new GeneralPractitioner(id: 'GP01', name: 'Dr Amira Hassan')
def hca = new HealthcareAssistant(id: 'HCA01', name: 'Priya Shah')
def appt = { String id, Patient p, Clinician c, AppointmentType t, String when ->
    new Appointment(id, p, c, t, LocalDateTime.parse(when))
}
def existing = [appt('A1', p1, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T09:00')]

// Qualified clinician
def qualified = new ClinicianQualifiedRule()
assert qualified.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T10:00'), existing) == null
assert qualified.check(appt('X', p2, hca, AppointmentType.GP_CONSULTATION, '2026-12-07T10:00'), existing) ==
       'Healthcare assistant cannot provide a GP consultation'

// Opening hours: Monday to Friday, 08:00 to 18:30
def hours = new OpeningHoursRule()
assert hours.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T08:00'), []) == null
assert hours.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T18:20'), []) == null   // ends 18:30
assert hours.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T07:50'), []).startsWith('outside')
assert hours.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T18:25'), []).startsWith('outside')
assert hours.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-12T09:00'), []) ==
       'the surgery is closed on Saturday'

// No double booking of a clinician
def clinicianRule = new NoClinicianOverlapRule()
assert clinicianRule.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T09:05'), existing) ==
       'Dr Amira Hassan is already booked (A1)'
assert clinicianRule.check(appt('X', p2, gp, AppointmentType.GP_CONSULTATION, '2026-12-07T09:10'), existing) == null

// No double booking of a patient, even with a different clinician
def patientRule = new NoPatientOverlapRule()
assert patientRule.check(appt('X', p1, hca, AppointmentType.BLOOD_TEST, '2026-12-07T09:05'), existing) ==
       'patient already has an appointment at that time (A1)'

// Any class (or closure) that implements check() is a BookingRule
BookingRule noLateBloods = { Appointment c, List<Appointment> e ->
    (c.type == AppointmentType.BLOOD_TEST && c.start.hour >= 12) ? 'blood tests are morning only' : null
} as BookingRule
assert noLateBloods.check(appt('X', p2, hca, AppointmentType.BLOOD_TEST, '2026-12-07T14:00'), []) == 'blood tests are morning only'

println 'Step 5 passed: booking rules'
