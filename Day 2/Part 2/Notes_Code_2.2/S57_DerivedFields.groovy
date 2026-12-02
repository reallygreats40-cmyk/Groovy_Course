// S57_DerivedFields.groovy
// Business rules that DERIVE new fields: priority, due date and status label.
import java.time.DayOfWeek
import java.time.LocalDate

def statusLabels = [N: 'New', P: 'In progress', C: 'Closed']      // lookup rule
def today = LocalDate.parse('2026-11-10')

def tickets = [[id: 'T1', opened: '2026-11-02', value: 1200.00, code: 'P', vip: false],
               [id: 'T2', opened: '2026-11-09', value: 90.00,   code: 'N', vip: true],
               [id: 'T3', opened: '2026-11-07', value: 300.00,  code: 'X', vip: false]]

for (t in tickets) {
    def opened = LocalDate.parse(t.opened)
    def age = java.time.temporal.ChronoUnit.DAYS.between(opened, today)

    // Priority: VIP or high value first, then by age
    def priority = (t.vip || t.value >= 1000) ? 'P1' :
                   age > 5                    ? 'P2' : 'P3'

    // Due date: 3 working days for P1, otherwise 10 calendar days
    def due = opened
    if (priority == 'P1') {
        def added = 0
        while (added < 3) {
            due = due.plusDays(1)
            if (!(due.dayOfWeek in [DayOfWeek.SATURDAY, DayOfWeek.SUNDAY])) added++
        }
    } else {
        due = opened.plusDays(10)
    }

    def label = statusLabels[t.code] ?: "Unknown code ${t.code}"
    def flag = due < today && t.code != 'C' ? 'OVERDUE' : ''
    println "${t.id} age ${age.toString().padLeft(2)}d ${priority} due ${due} ${label.padRight(17)} ${flag}"
}
