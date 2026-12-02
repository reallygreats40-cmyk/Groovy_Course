// DayListSection.groovy
// STEP 8 (provided as a worked example). Each clinician's appointments
// for the day, in time order.
import java.time.LocalDate

class DayListSection extends ClinicReportSection {
    String getTitle() { 'Day list' }

    List<String> lines(Clinic clinic, LocalDate date) {
        def out = []
        clinic.clinicians.sort(false) { it.name }.each { c ->
            def list = clinic.dayList(c.id, date)
            if (list) {
                out << "${c}:".toString()
                list.each { a ->
                    out << "  ${a.start.toLocalTime()}  ${a.type.label.padRight(18)} ${NhsNumber.mask(a.patient.nhsNumber)}  ${a.status}".toString()
                }
            }
        }
        out
    }
}
