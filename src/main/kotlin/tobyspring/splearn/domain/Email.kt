package tobyspring.splearn.domain

import jakarta.persistence.Embeddable
import java.util.regex.Pattern

@Embeddable
data class Email(val address: String) {

    companion object {
        private val EMAIL_PATTERN =
            Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")
    }

    init {
        require(EMAIL_PATTERN.matcher(address).matches()) { "이메일 형식이 바르지 않습니다: $address" }
    }
}
