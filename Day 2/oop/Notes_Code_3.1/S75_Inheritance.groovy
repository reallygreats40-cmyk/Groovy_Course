// S75_Inheritance.groovy
// A subclass EXTENDS a superclass: it inherits its properties and methods,
// adds its own, and can OVERRIDE methods to change behaviour.

class StaffMember {
    String name
    String department
    protected BigDecimal baseRate                    // visible to subclasses

    StaffMember(String name, String department, BigDecimal baseRate) {
        this.name = name; this.department = department; this.baseRate = baseRate
    }
    BigDecimal monthlyCost() { baseRate }
    String describe() { "${name} (${department})" }
}

class SalariedStaff extends StaffMember {
    BigDecimal pensionRate
    SalariedStaff(String name, String dept, BigDecimal annual, BigDecimal pensionRate) {
        super(name, dept, annual / 12)               // call the superclass constructor
        this.pensionRate = pensionRate
    }
    @Override
    BigDecimal monthlyCost() {                        // replace the inherited behaviour ...
        (baseRate * (1 + pensionRate)).setScale(2, java.math.RoundingMode.HALF_UP)
    }
}

class HourlyStaff extends StaffMember {
    int hoursThisMonth
    HourlyStaff(String name, String dept, BigDecimal hourly, int hours) {
        super(name, dept, hourly)
        this.hoursThisMonth = hours
    }
    @Override BigDecimal monthlyCost() { baseRate * hoursThisMonth }
    @Override String describe() { super.describe() + ", hourly" }   // ... or extend it
}

def ada = new SalariedStaff('Ada', 'Finance', 42000.00, 0.05)
def ben = new HourlyStaff('Ben', 'Warehouse', 13.50, 120)
for (s in [ada, ben]) println "${s.describe().padRight(26)} ${s.monthlyCost()}"

println "ben is a StaffMember? ${ben instanceof StaffMember}, an HourlyStaff? ${ben instanceof HourlyStaff}"
println "superclass of HourlyStaff: ${HourlyStaff.superclass.simpleName}"
