// WorkloadSection.groovy
// STEP 8. Booked minutes per clinician, busiest first.
import java.time.LocalDate

class WorkloadSection extends ClinicReportSection {
    // TODO 8.3: return 'Clinician workload'
    String getTitle() { '' }

    // TODO 8.4: take clinic.bookedMinutes(date), sort it busiest first
    //           (.sort { -it.value }), and turn each entry into
    //           "${name.padRight(18)} ${mins} min"
    List<String> lines(Clinic clinic, LocalDate date) { [] }
}
