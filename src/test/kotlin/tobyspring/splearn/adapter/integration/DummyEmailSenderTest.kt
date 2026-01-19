package tobyspring.splearn.adapter.integration

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junitpioneer.jupiter.StdIo
import org.junitpioneer.jupiter.StdOut
import tobyspring.splearn.domain.Email

class DummyEmailSenderTest {

    @Test
    @StdIo
    fun dummyEmailSender(out : StdOut) {
        val emailSender = DummyEmailSender()
        emailSender.send(Email("toby@splearn.app"),"subject", "body")

        assertThat(out.capturedLines()[0]).isEqualTo("DummyEmailSender send email: toby@splearn.app")
    }
}