// Patient.groovy
// STEP 2. A registered patient. The constructor rejects invalid data,
// so every Patient object is valid.
import java.time.LocalDate
import java.time.Period

class Patient {
    final String nhsNumber
    final String firstName
    final String lastName
    final LocalDate dateOfBirth
    final String postcode

    Patient(String nhsNumber, String firstName, String lastName, LocalDate dateOfBirth, String postcode) {
        // TODO 2.4: throw IllegalArgumentException when:
        //   - the NHS number is not valid       message: "invalid NHS number: ${nhsNumber}"
        //   - first or last name is blank       message: 'first and last name are required'
        //   - dateOfBirth is null               message: 'date of birth is required'
        //   - dateOfBirth is after today        message: "date of birth is in the future: ${dateOfBirth}"

        // TODO 2.5: store cleaned values: the NHS number without spaces, the
        //           names trimmed, and the postcode trimmed and in capitals
        this.nhsNumber = nhsNumber
        this.firstName = firstName
        this.lastName = lastName
        this.dateOfBirth = dateOfBirth
        this.postcode = postcode
    }

    // TODO 2.6: return the first and last name separated by a space
    String getFullName() { '' }

    // TODO 2.7: return the age in whole years on the given date
    //           Hint: Period.between(dateOfBirth, date).years
    int ageOn(LocalDate date) { 0 }

    // Provided: shows the masked NHS number, never the full one
    String toString() { "${fullName} (${NhsNumber.mask(nhsNumber)})" }
}
