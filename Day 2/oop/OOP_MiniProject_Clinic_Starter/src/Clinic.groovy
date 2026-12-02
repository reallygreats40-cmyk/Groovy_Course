// Clinic.groovy
// STEP 6. The surgery: it holds patients, clinicians and appointments,
// applies the booking rules, and answers questions about the day.
import java.math.RoundingMode
import java.time.LocalDate
import java.time.LocalDateTime

class Clinic {
    final String name
    private Map<String, Patient> patients = [:]
    private Map<String, Clinician> clinicians = [:]
    private List<Appointment> appointments = []
    List<BookingRule> rules = [new ClinicianQualifiedRule(), new OpeningHoursRule(),
                               new NoClinicianOverlapRule(), new NoPatientOverlapRule()]

    Clinic(String name) { this.name = name }

    // ---- Registration (provided) ---------------------------------------
    void addPatient(Patient p) {
        if (patients.containsKey(p.nhsNumber))
            throw new IllegalArgumentException("patient already registered: ${p.nhsNumber}")
        patients[p.nhsNumber] = p
    }

    // TODO 6.1: add the clinician, keyed by id; throw IllegalArgumentException
    //           "clinician already exists: ${c.id}" for a duplicate id
    void addClinician(Clinician c) { }

    Patient findPatient(String nhsNumber) { patients[NhsNumber.clean(nhsNumber)] }
    Clinician findClinician(String id) { clinicians[id] }
    List<Patient> getPatients() { patients.values() as List }
    List<Clinician> getClinicians() { clinicians.values() as List }
    List<Appointment> getAppointments() { appointments.asImmutable() }   // read-only view

    // ---- Booking --------------------------------------------------------
    // TODO 6.2: complete book():
    //   a) find the patient and clinician; throw IllegalArgumentException
    //      "unknown patient: ${nhsNumber}" / "unknown clinician: ${clinicianId}" when missing,
    //      and 'appointment type is required' when type is null
    //   b) create the candidate Appointment
    //   c) active = the existing appointments that are not CANCELLED
    //   d) problems = rules.collect { it.check(candidate, active) }.findAll()
    //   e) if there are problems, throw new BookingRefusedException(id, problems)
    //   f) otherwise audit('booked'), add the candidate to appointments, return it
    Appointment book(String id, String nhsNumber, String clinicianId, AppointmentType type, LocalDateTime start) {
        null
    }

    Appointment findAppointment(String id) { appointments.find { it.id == id } }

    // ---- Questions about a day -----------------------------------------
    // Provided: every appointment on the date
    List<Appointment> onDate(LocalDate date) {
        appointments.findAll { it.start.toLocalDate() == date }
    }

    // TODO 6.3: one clinician's appointments on the date, sorted by start time
    List<Appointment> dayList(String clinicianId, LocalDate date) { [] }

    // TODO 6.4: count the appointments on the date by status (countBy)
    Map<AppointmentStatus, Integer> statusCounts(LocalDate date) { [:] }

    // TODO 6.5: DNA rate = DID_NOT_ATTEND * 100 / (DID_NOT_ATTEND + COMPLETED),
    //           rounded to 1 decimal place with setScale(1, RoundingMode.HALF_UP).
    //           Return 0.0 when both counts are zero.
    BigDecimal dnaRate(LocalDate date) { 0.0 }

    // TODO 6.6: minutes booked per clinician name on the date, ignoring
    //           CANCELLED appointments. Hint: findAll, groupBy { it.clinician.name },
    //           collectEntries { name, list -> [name, list.sum { it.type.minutes }] }
    Map<String, Integer> bookedMinutes(LocalDate date) { [:] }
}
