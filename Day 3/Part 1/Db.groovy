import groovy.sql.Sql

class Db {
    static final String URL  = 'jdbc:mysql://localhost:3306/shopdb'
    static final String USER = 'groovy'
    static final String PASS = 'groovy123'

    static Sql connect() {
        Sql.newInstance(URL, USER, PASS)
    }
}
