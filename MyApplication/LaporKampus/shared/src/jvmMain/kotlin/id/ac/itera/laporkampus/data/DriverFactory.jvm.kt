package id.ac.itera.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import java.io.File

actual class DriverFactory(private val dbPath: String = defaultDbPath()) {
    actual fun createDriver(): SqlDriver {
        val url = if (dbPath == JdbcSqliteDriver.IN_MEMORY) {
            JdbcSqliteDriver.IN_MEMORY
        } else {
            File(dbPath).parentFile?.mkdirs()
            "jdbc:sqlite:$dbPath"
        }
        val driver = JdbcSqliteDriver(url)
        if (dbPath == JdbcSqliteDriver.IN_MEMORY) {
            LaporKampusDb.Schema.create(driver)
        } else {
            runCatching { LaporKampusDb.Schema.create(driver) }
        }
        return driver
    }

    companion object {
        private fun defaultDbPath(): String {
            val home = System.getProperty("user.home") ?: "."
            return "$home/.laporkampus/laporkampus.db"
        }
    }
}
