// ClinicReportSection.groovy
// STEP 8. A section of the daily report. render() is shared; each subclass
// supplies its own title and lines (the template method pattern).
import java.time.LocalDate

abstract class ClinicReportSection {
    abstract String getTitle()
    abstract List<String> lines(Clinic clinic, LocalDate date)

    // Provided: title in capitals, a dashed underline, then the lines
    String render(Clinic clinic, LocalDate date) {
        def body = lines(clinic, date)
        ([title.toUpperCase(), '-' * title.length()] + (body ?: ['(nothing to report)'])).join('\n')
    }
}
