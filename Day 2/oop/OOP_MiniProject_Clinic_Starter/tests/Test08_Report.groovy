// Test08_Report.groovy
// Step 8 tests: report sections and the daily report.
import java.time.LocalDate

def clinic = new ClinicLoader().load('Riverside Health Centre', new File('data'))
def day = LocalDate.of(2026, 12, 7)

// Each section is a ClinicReportSection with its own title and lines
def sections = [new DayListSection(), new AttendanceSection(), new WorkloadSection()]
assert sections.every { it instanceof ClinicReportSection }
assert sections*.title == ['Day list', 'Attendance', 'Clinician workload']

def attendance = new AttendanceSection().lines(clinic, day)
assert attendance.contains('COMPLETED       5')
assert attendance.last() == 'DNA rate        28.6%'

def workload = new WorkloadSection().lines(clinic, day)
assert workload.first().startsWith('Dr Amira Hassan')                 // busiest first

// render() adds the heading; an empty day says so
def empty = new DayListSection().render(clinic, LocalDate.of(2026, 12, 8))
assert empty == 'DAY LIST\n--------\n(nothing to report)'

// The whole report contains every section, and masks NHS numbers
def report = new DailyReport().build(clinic, day)
assert report.startsWith('Riverside Health Centre: daily report for 2026-12-07')
assert ['DAY LIST', 'ATTENDANCE', 'CLINICIAN WORKLOAD'].every { report.contains(it) }
assert !report.contains('9995260182')

println 'Step 8 passed: report'
