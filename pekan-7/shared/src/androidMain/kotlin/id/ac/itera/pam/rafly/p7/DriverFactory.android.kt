package id.ac.itera.pam.rafly.p7

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.pam.rafly.p7.db.CatatanDb

actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        CatatanDb.Schema.create(driver)
        return driver
    }
}
