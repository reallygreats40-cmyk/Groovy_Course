// Test04_Appointment.groovy
// Step 4 tests: Appointment, its status changes and the AuditTrail trait.
import java.time.LocalDate
import java.time.LocalDateTime

def fails = { Class expected, Closure code ->
    try { code(); false } catch (Throwable e) { expected.isInstance(e) }
}

def patient = new Patient('9995260182', 'Amara', 'Okafor', LocalDate.of(1958, 3, 14), 'WV1 4LY')
def gp = new GeneralPractitioner(id: 'GP01', name: 'Dr Amira Hassan')
def at = { String hhmm -> LocalDateTime.parse("2026-12-07T${hhmm}") }

def a = new Appointment('A001', patient, gp, AppointmentType.GP_CONSULTATION, at('08:30'))
assert a.status == AppointmentStatus.BOOKED
assert a.end == at('08:40')                                        // 10-minute slot

// Overlap: touching slots do not overlap; slots that share time do
def next = new Appointment('A002', patient, gp, AppointmentType.GP_CONSULTATION, at('08:40'))
def clash = new Appointment('A003', patient, gp, AppointmentType.MEDICATION_REVIEW, at('08:35'))
assert !a.overlaps(next)
assert a.overlaps(clash) && clash.overlaps(a)

// Allowed path: BOOKED -> ARRIVED -> COMPLETED
a.arrive()
a.complete()
assert a.status == AppointmentStatus.COMPLETED
assert a.auditLog == ['BOOKED -> ARRIVED', 'ARRIVED -> COMPLETED']

// Moves that are not allowed throw IllegalStateException
assert fails(IllegalStateException) { a.cancel('too late') }       // already completed
assert fails(IllegalStateException) { next.complete() }            // must arrive first
next.markDidNotAttend()
assert fails(IllegalStateException) { next.arrive() }              // DNA is final

// The status cannot be set directly
assert fails(UnsupportedOperationException) { clash.status = AppointmentStatus.COMPLETED }
clash.cancel('patient phoned')
assert clash.auditLog == ['BOOKED -> CANCELLED', 'reason: patient phoned']
assert clash instanceof AuditTrail

println 'Step 4 passed: appointments'
