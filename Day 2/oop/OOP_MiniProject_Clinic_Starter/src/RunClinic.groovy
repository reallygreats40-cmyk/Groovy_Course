// RunClinic.groovy
// The finished application: load the data, list the rejected rows,
// book one more appointment, and print the report for Monday 7 December 2026.
import java.time.LocalDate
import java.time.LocalDateTime

def loader = new ClinicLoader()
def clinic = loader.load('Riverside Health Centre', new File('data'))
println "Loaded ${clinic.patients.size()} patients, ${clinic.clinicians.size()} clinicians, " +
        "${clinic.appointments.size()} appointments; ${loader.rejected.size()} rows rejected:"
loader.rejected.each { println "  ${it}" }

// A receptionist books a same-day appointment
try {
    def a = clinic.book('A017', '9993909963', 'GP02', AppointmentType.GP_CONSULTATION,
                        LocalDateTime.parse('2026-12-07T11:30'))
    println "\nBooked: ${a}"
} catch (IllegalArgumentException | BookingRefusedException e) {
    println "\nNot booked: ${e.message}"
}

println()
println new DailyReport().build(clinic, LocalDate.of(2026, 12, 7))
