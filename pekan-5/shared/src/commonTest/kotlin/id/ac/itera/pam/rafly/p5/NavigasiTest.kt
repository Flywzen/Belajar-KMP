package id.ac.itera.pam.rafly.p5

import kotlin.test.Test
import kotlin.test.assertEquals

class NavigasiTest {
    @Test
    fun routeDetailMembawaIdDanJudul() {
        val rute = RouteDetail(itemId = 2, judul = "Passing Data")
        assertEquals(2, rute.itemId)
        assertEquals("Passing Data", rute.judul)
    }
}
