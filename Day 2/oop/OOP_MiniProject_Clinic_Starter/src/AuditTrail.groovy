// AuditTrail.groovy
// A trait that gives any class a list of audit events.
trait AuditTrail {
    List<String> auditLog = []

    void audit(String event) { auditLog << event }
}
