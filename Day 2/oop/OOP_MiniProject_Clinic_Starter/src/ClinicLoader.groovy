// ClinicLoader.groovy
// STEP 7. Builds a Clinic from three CSV files. Rows that fail are not loaded;
// each is recorded in 'rejected' with the file, line and reason.
import java.time.LocalDate
import java.time.LocalDateTime

class ClinicLoader {
    List<String> rejected = []

    // Provided: load the three files in order
    Clinic load(String clinicName, File folder) {
        def clinic = new Clinic(clinicName)
        loadClinicians(clinic, new File(folder, 'clinicians.csv'))
        loadPatients(clinic, new File(folder, 'patients.csv'))
        loadAppointments(clinic, new File(folder, 'appointments.csv'))
        clinic
    }

    // Provided: read a CSV file into a list of maps, adding the line number to each
    List<Map> readCsv(File file) {
        def lines = file.readLines()
        def header = lines[0].split(',') as List
        def rows = []
        lines.drop(1).eachWithIndex { line, i ->
            def values = line.split(',', -1) as List
            def row = [header, values].transpose().collectEntries()
            row.line = i + 2                       // line 1 is the header
            rows << row
        }
        rows
    }

    // TODO 7.1: for each row, use a switch on the role (trimmed, in capitals):
    //   'GP' -> GeneralPractitioner, 'NURSE' -> PracticeNurse, 'HCA' -> HealthcareAssistant
    //   (create each with id: row.clinician_id, name: row.name), then addClinician.
    //   default: reject(file, row, "unknown role ${row.role}") and continue
    void loadClinicians(Clinic clinic, File file) {
    }

    // TODO 7.2: for each row, inside try:
    //   dob = row.date_of_birth ? LocalDate.parse(row.date_of_birth) : null
    //   clinic.addPatient(new Patient(row.nhs_number, row.first_name, row.last_name, dob, row.postcode))
    //   catch (IllegalArgumentException | java.time.format.DateTimeParseException e)
    //   and call reject(file, row, e.message)
    void loadPatients(Clinic clinic, File file) {
    }

    // TODO 7.3: for each row, inside try:
    //   a) type = AppointmentType.fromCode(row.type); if null, throw
    //      new IllegalArgumentException("unknown appointment type ${row.type}")
    //   b) start = LocalDateTime.parse("${row.date}T${row.time}")
    //   c) appt = clinic.book(row.appointment_id, row.nhs_number, row.clinician_id, type, start)
    //   d) applyStatus(appt, row.status)
    //   catch (IllegalArgumentException | BookingRefusedException e) and reject the row
    void loadAppointments(Clinic clinic, File file) {
    }

    // TODO 7.4: move a newly booked appointment to the status in the file:
    //   'BOOKED' nothing; 'ARRIVED' arrive(); 'COMPLETED' arrive() then complete();
    //   'DNA' markDidNotAttend(); 'CANCELLED' cancel('cancelled before loading');
    //   anything else: throw new IllegalArgumentException("unknown status ${status}")
    void applyStatus(Appointment appt, String status) {
    }

    // Provided
    private void reject(File file, Map row, String reason) {
        rejected << "${file.name} line ${row.line}: ${reason}".toString()
    }
}
