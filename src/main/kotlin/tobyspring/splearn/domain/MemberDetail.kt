package tobyspring.splearn.domain

import jakarta.persistence.Entity
import java.time.LocalDateTime

@Entity
class MemberDetail(
    val profile: String,
    val introduction: String,
    val registeredAt: LocalDateTime,
    val activatedAt: LocalDateTime?,
    val deactivatedAt: LocalDateTime?
)