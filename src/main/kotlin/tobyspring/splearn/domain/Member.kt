package tobyspring.splearn.domain

import jakarta.persistence.Entity
import jakarta.persistence.OneToOne
import org.hibernate.annotations.NaturalId
import org.hibernate.annotations.NaturalIdCache
import org.hibernate.proxy.HibernateProxy

@Entity
@NaturalIdCache
class Member(
    @NaturalId
    val email: Email,
    var nickname: String,
    var passwordHash: String,
    // TODO private or Not?
    var status: MemberStatus = MemberStatus.PENDING,
    @OneToOne
    val detail: MemberDetail
) : AbstractEntity() {
    companion object {
        fun register(registerRequest: MemberRegisterRequest, passwordEncoder: PasswordEncoder): Member {
            return Member(
                email = Email(registerRequest.email),
                nickname = registerRequest.nickname,
                passwordHash = passwordEncoder.encode(registerRequest.password)
            )
        }
    }

    fun activate() {
        check(status == MemberStatus.PENDING) { "PENDING 상태가 아닙니다." }
        status = MemberStatus.ACTIVE
    }

    fun deactivate() {
        check(status == MemberStatus.ACTIVE) { "ACTIVE 상태가 아닙니다." }
        status = MemberStatus.DEACTIVATED
    }

    fun verifyPassword(password: String, passwordEncoder: PasswordEncoder): Boolean {
        return passwordEncoder.matches(password, this.passwordHash)
    }

    fun changeNickname(nickname: String) {
        this.nickname = nickname
    }

    fun changePassword(password: String, passwordEncoder: PasswordEncoder) {
        this.passwordHash = passwordEncoder.encode(password)
    }

    fun isActive(): Boolean = this.status == MemberStatus.ACTIVE

    final override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null) return false

        val otherEffectiveClass = if (other is HibernateProxy) other.hibernateLazyInitializer.persistentClass else other.javaClass
        val thisEffectiveClass = if (this is HibernateProxy) hibernateLazyInitializer.persistentClass else javaClass
        if (thisEffectiveClass != otherEffectiveClass) return false

        other as Member
        return id == other.id
    }

    final override fun hashCode(): Int {
        return (if (this is HibernateProxy) hibernateLazyInitializer.persistentClass else javaClass).hashCode()
    }

    override fun toString(): String {
        return "Member(email=$email, nickname='$nickname', passwordHash='$passwordHash', status=$status) ${super.toString()}"
    }

}