// Test03_Clinicians.groovy
// Step 3 tests: the Clinician class hierarchy.
def fails = { Class expected, Closure code ->
    try { code(); false } catch (Throwable e) { expected.isInstance(e) }
}

def gp = new GeneralPractitioner(id: 'GP01', name: 'Dr Amira Hassan')
def nurse = new PracticeNurse(id: 'N01', name: 'Sarah Mitchell')
def hca = new HealthcareAssistant(id: 'HCA01', name: 'Priya Shah')

// Each subclass is a Clinician
assert [gp, nurse, hca].every { it instanceof Clinician }

// Each subclass knows its own skills (polymorphism: one call, three answers)
assert gp.canPerform(AppointmentType.MEDICATION_REVIEW)
assert !gp.canPerform(AppointmentType.VACCINATION)
assert nurse.canPerform(AppointmentType.VACCINATION)
assert hca.canPerform(AppointmentType.BLOOD_TEST)
assert !hca.canPerform(AppointmentType.GP_CONSULTATION)

def whoCanVaccinate = [gp, nurse, hca].findAll { it.canPerform(AppointmentType.VACCINATION) }
assert whoCanVaccinate*.id == ['N01']

assert nurse.toString() == 'Sarah Mitchell (Practice nurse)'

// Clinician is abstract, so it cannot be created directly
assert fails(InstantiationException) { Clinician.newInstance() }

println 'Step 3 passed: clinicians'
