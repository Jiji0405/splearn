package tobyspring.splearn.domain

import org.junit.jupiter.api.Test

class EmailTest {
    @Test
    fun equality() {
        val email1 = Email("toby@splearn.app")
        val email2 = Email("toby@splearn.app")

        assert(email1 == email2)
    }
}