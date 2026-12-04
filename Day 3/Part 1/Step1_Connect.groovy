def sql = Db.connect()

def row = sql.firstRow('SELECT VERSION() AS version, DATABASE() AS db')
println "Connected to database ${row.db}"
println "Server version: ${row.version}"

sql.close()
