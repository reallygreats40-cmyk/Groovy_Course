// DailyReport.groovy
// STEP 8 (provided).
// Joins any list of sections into one report. Adding a new section
// needs a new subclass only; this class does not change.
import java.time.LocalDate

class DailyReport {
    List<ClinicReportSection> sections = [new DayListSection(), new AttendanceSection(), new WorkloadSection()]

    String build(Clinic clinic, LocalDate date) {
        def heading = "${clinic.name}: daily report for ${date}"
        def underline = '=' * heading.length()
        ([heading + '\n' + underline] + sections.collect { it.render(clinic, date) }).join('\n\n')
    }
}
