// Test06_Clinic.groovy
// Step 6 tests: the Clinic class brings patients, clinicians,
// appointments and rules together.
import java.time.LocalDate
import java.time.LocalDateTime

def fails = { Class expected, Closure code ->
    try { code(); false } catch (Throwable e) { expected.isInstance(e) }
}
def at = { String hhmm -> LocalDateTime.parse("2026-12-07T${hhmm}") }
def day = LocalDate.of(2026, 12, 7)

def clinic = new Clinic('Riverside Health Centre')
clinic.addPatient(new Patient('9995260182', 'Amara', 'Okafor', LocalDate.of(1958, 3, 14), 'WV1 4LY'))
clinic.addPatient(new Patient('9991590838', 'Thomas', 'Bennett', LocalDate.of(1990, 7, 2), 'WV3 9QS'))
clinic.addClinician(new GeneralPractitioner(id: 'GP01', name: 'Dr Amira Hassan'))
clinic.addClinician(new PracticeNurse(id: 'N01', name: 'Sarah Mitchell'))

// Registration refuses duplicates
assert fails(IllegalArgumentException) {
    clinic.addPatient(new Patient('9995260182', 'Amara', 'Okafor', LocalDate.of(1958, 3, 14), 'WV1 4LY'))
}
assert clinic.findPatient('999 526 0182').fullName == 'Amara Okafor'

// Booking: accepted, then refused for a clash, an unknown patient and a closed day
def a1 = clinic.book('A1', '9995260182', 'GP01', AppointmentType.GP_CONSULTATION, at('09:00'))
assert a1.auditLog == ['booked']
def refused = null
try {
    clinic.book('A2', '9991590838', 'GP01', AppointmentType.MEDICATION_REVIEW, at('08:55'))
} catch (BookingRefusedException e) {
    refused = e
}
assert refused.problems == ['Dr Amira Hassan is already booked (A1)']
assert fails(IllegalArgumentException) { clinic.book('A3', '9990000000', 'GP01', AppointmentType.GP_CONSULTATION, at('11:00')) }
assert fails(BookingRefusedException) {
    clinic.book('A4', '9991590838', 'N01', AppointmentType.VACCINATION, LocalDateTime.parse('2026-12-12T09:00'))
}

// A cancelled appointment frees its slot
a1.cancel('patient phoned')
def a5 = clinic.book('A5', '9991590838', 'GP01', AppointmentType.GP_CONSULTATION, at('09:00'))
def a6 = clinic.book('A6', '9995260182', 'N01', AppointmentType.BLOOD_TEST, at('08:30'))
def a7 = clinic.book('A7', '9995260182', 'GP01', AppointmentType.MEDICATION_REVIEW, at('10:00'))
a5.arrive(); a5.complete()
a7.markDidNotAttend()

// Questions about the day
assert clinic.appointments.size() == 4
assert fails(UnsupportedOperationException) { clinic.appointments << a1 }   // read-only view
assert clinic.dayList('GP01', day)*.id == ['A1', 'A5', 'A7']
assert clinic.statusCounts(day) == [(AppointmentStatus.CANCELLED): 1, (AppointmentStatus.COMPLETED): 1,
                                    (AppointmentStatus.BOOKED): 1, (AppointmentStatus.DID_NOT_ATTEND): 1]
assert clinic.dnaRate(day) == 50.0
assert clinic.bookedMinutes(day) == ['Dr Amira Hassan': 30, 'Sarah Mitchell': 10]
assert clinic.dnaRate(LocalDate.of(2026, 12, 8)) == 0.0                     // no appointments

println 'Step 6 passed: clinic'
