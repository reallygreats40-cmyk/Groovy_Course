// OpeningHoursRule.groovy
// STEP 5. The surgery is open Monday to Friday, 08:00 to 18:30.
import java.time.DayOfWeek
import java.time.LocalTime

class OpeningHoursRule implements BookingRule {
    LocalTime opens = LocalTime.of(8, 0)
    LocalTime closes = LocalTime.of(18, 30)

    // TODO 5.2: use if statements to return:
    //   - 'the surgery is closed on Saturday' (or Sunday) at a weekend
    //       Hint: candidate.start.dayOfWeek == DayOfWeek.SATURDAY
    //   - "outside opening hours (${opens} to ${closes})" when the start is
    //       before opens or the END is after closes
    //   - null otherwise
    String check(Appointment candidate, List<Appointment> existing) {
        null
    }
}
