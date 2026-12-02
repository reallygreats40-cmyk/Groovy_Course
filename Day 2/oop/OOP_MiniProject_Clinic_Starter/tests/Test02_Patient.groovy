// Test02_Patient.groovy
// Step 2 tests: NhsNumber and Patient.
import java.time.LocalDate

// A small helper: true when the code throws the expected exception
def fails = { Class expected, Closure code ->
    try { code(); false } catch (Throwable e) { expected.isInstance(e) }
}

// NHS number check digit (Modulus 11)
assert NhsNumber.isValid('9995260182')
assert NhsNumber.isValid('999 186 0916')        // spaces are allowed
assert !NhsNumber.isValid('9995260183')         // wrong check digit
assert !NhsNumber.isValid('99952601')           // too short
assert !NhsNumber.isValid('ABC5260182')         // not digits
assert !NhsNumber.isValid(null)
assert NhsNumber.clean('999 186 0916') == '9991860916'
assert NhsNumber.mask('9995260182') == '*** *** 0182'

// A valid patient, with cleaned values and derived properties
def p = new Patient('999 186 0916', ' Imran ', 'Siddiqui', LocalDate.of(1949, 1, 30), 'wv6 0pl')
assert p.nhsNumber == '9991860916'
assert p.fullName == 'Imran Siddiqui'
assert p.postcode == 'WV6 0PL'
assert p.ageOn(LocalDate.of(2026, 12, 7)) == 77
assert p.toString() == 'Imran Siddiqui (*** *** 0916)'

// Invalid data is refused, so every Patient object is valid
assert fails(IllegalArgumentException) { new Patient('9995260183', 'Eleanor', 'Price', LocalDate.of(1966, 4, 5), 'WV1 2EE') }
assert fails(IllegalArgumentException) { new Patient('9998219930', 'Daniel', 'Clarke', null, 'WV3 7JJ') }
assert fails(IllegalArgumentException) { new Patient('9998219930', 'Daniel', 'Clarke', LocalDate.now().plusDays(1), 'WV3 7JJ') }
assert fails(IllegalArgumentException) { new Patient('9998219930', '', 'Clarke', LocalDate.of(1980, 1, 1), 'WV3 7JJ') }

// Properties are read-only once the patient exists
assert fails(ReadOnlyPropertyException) { p.nhsNumber = '9995260182' }

println 'Step 2 passed: NhsNumber and Patient'
