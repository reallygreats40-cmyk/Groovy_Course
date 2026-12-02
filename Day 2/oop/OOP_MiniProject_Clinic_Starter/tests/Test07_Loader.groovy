// Test07_Loader.groovy
// Step 7 tests: loading the CSV files and recording rejected rows.
// Run from the project folder so that data/ is found.
import java.time.LocalDate

def loader = new ClinicLoader()
def clinic = loader.load('Riverside Health Centre', new File('data'))

// What was loaded
assert clinic.clinicians.size() == 4
assert clinic.patients.size() == 8
assert clinic.appointments.size() == 10
assert clinic.findPatient('9991860916').fullName == 'Imran Siddiqui'    // spaces removed
assert clinic.findAppointment('A001').status == AppointmentStatus.COMPLETED
assert clinic.findAppointment('A002').status == AppointmentStatus.DID_NOT_ATTEND
assert clinic.findAppointment('A012').status == AppointmentStatus.CANCELLED

// What was rejected, and why
assert loader.rejected.size() == 9
assert loader.rejected.count { it.startsWith('clinicians.csv') } == 1
assert loader.rejected.count { it.startsWith('patients.csv') } == 2
assert loader.rejected.count { it.startsWith('appointments.csv') } == 6
assert loader.rejected.contains('clinicians.csv line 6: unknown role PHYSIO')
assert loader.rejected.contains('patients.csv line 8: invalid NHS number: 9995260183')
assert loader.rejected.any { it.contains('A008 refused: Dr Amira Hassan is already booked (A003)') }
assert loader.rejected.contains('patients.csv line 10: date of birth is required')
assert loader.rejected.any { it.contains('unknown appointment type XRAY') }

loader.rejected.each { println "  rejected: ${it}" }
println 'Step 7 passed: loader'
