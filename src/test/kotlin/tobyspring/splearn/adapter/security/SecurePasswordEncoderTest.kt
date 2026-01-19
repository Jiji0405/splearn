package tobyspring.splearn.adapter.security

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class SecurePasswordEncoderTest {
    
    @Test
    fun securePasswordEncoder() {
        val passwordEncoder = SecurePasswordEncoder()

        val passwordHash = passwordEncoder.encode("secret")

        assertThat(passwordEncoder.matches("secret", passwordHash)).isTrue
        assertThat(passwordEncoder.matches("wrong", passwordHash)).isFalse
    }

}