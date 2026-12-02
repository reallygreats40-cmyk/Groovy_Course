// AttendanceSection.groovy
// STEP 8. How many appointments ended in each status, and the DNA rate.
import java.time.LocalDate

class AttendanceSection extends ClinicReportSection {
    // TODO 8.1: return 'Attendance'
    String getTitle() { '' }

    // TODO 8.2: one line per status, e.g. 'COMPLETED       5'
    //           ("${s.toString().padRight(15)} ${count}", using 0 when missing),
    //           then a last line "DNA rate        ${clinic.dnaRate(date)}%"
    //           Hint: AppointmentStatus.values().collect { s -> ... }
    List<String> lines(Clinic clinic, LocalDate date) { [] }
}
