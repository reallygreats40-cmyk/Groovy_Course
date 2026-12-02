// S73_Encapsulation.groovy
// Protect an object's data: validate changes, and expose read-only values.

class Account {
    final String id                         // final: set once, in the constructor
    private BigDecimal balance = 0.00
    private List<String> history = []

    Account(String id) { this.id = id }

    BigDecimal getBalance() { balance }     // read access
    void setBalance(BigDecimal value) {     // block direct writes: Groovy would otherwise
        throw new UnsupportedOperationException('use deposit() or withdraw()')  // set the field
    }

    void deposit(BigDecimal amount) {
        if (amount <= 0) throw new IllegalArgumentException("deposit must be positive: ${amount}")
        balance += amount
        history << "deposit ${amount}"
    }
    void withdraw(BigDecimal amount) {
        if (amount > balance) throw new IllegalStateException("insufficient funds for ${amount}")
        balance -= amount
        history << "withdraw ${amount}"
    }
    List<String> getHistory() { history.asImmutable() }   // callers cannot alter the list
}

def acc = new Account('ACC-1')
acc.deposit(100.00)
acc.withdraw(30.00)
for (bad in [{ acc.deposit(-5) }, { acc.withdraw(500) }, { acc.balance = 1_000_000 }]) {
    try { bad() } catch (Exception e) { println "refused: ${e.class.simpleName}" }
}
println "${acc.id} balance ${acc.balance}, history ${acc.history}"

// Note: Groovy does NOT enforce 'private' for code outside the class.
// Without the throwing setter, acc.balance = 1_000_000 would succeed.
// acc.@balance still reaches the field directly: treat private as a contract.
