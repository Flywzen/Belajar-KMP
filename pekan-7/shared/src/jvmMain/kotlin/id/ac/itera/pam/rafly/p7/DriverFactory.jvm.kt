package id.ac.itera.pam.rafly.p7

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.pam.rafly.p7.db.CatatanDb
import java.io.File

actual class DriverFactory actual constructor() {
    actual fun createDriver(): SqlDriver {
        val dbFile = File(System.getProperty("user.home"), ".catatan_p7.db")
        val belumAda = !dbFile.exists()
        val driver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}")
        if (belumAda) {
            CatatanDb.Schema.create(driver)
        }
        return driver
    }
}
