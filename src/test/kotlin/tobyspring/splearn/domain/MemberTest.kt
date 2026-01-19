package tobyspring.splearn.domain

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class MemberTest {

    lateinit var member: Member
    lateinit var passwordEncoder: PasswordEncoder

    @BeforeEach
    fun setUp() {
        passwordEncoder = createPasswordEncoder()
        member = Member.register(createMemberRegisterRequest(), passwordEncoder)
    }

    @Test
    fun createMember() {
        assertThat(member.status).isEqualTo(MemberStatus.PENDING)
    }

    @Test
    fun activate() {
        member.activate()

        assertThat(member.status).isEqualTo(MemberStatus.ACTIVE)
    }

    @Test
    fun activateFail() {
        member.activate()

        assertThatThrownBy { member.activate() }.isInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun deactivate() {
        member.activate()

        member.deactivate()

        assertThat(member.status).isEqualTo(MemberStatus.DEACTIVATED)
    }

    @Test
    fun deactivateFail() {
        member.activate()

        member.deactivate()

        assertThatThrownBy { member.deactivate() }.isInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun verifyPassword() {
        assertThat(member.verifyPassword("verysecret", passwordEncoder)).isTrue
        assertThat(member.verifyPassword("wrong", passwordEncoder)).isFalse
    }

    @Test
    fun changeNickname() {
        assertThat(member.nickname).isEqualTo("Charlie")

        member.changeNickname("Jude")

        assertThat(member.nickname).isEqualTo("Jude")
    }

    @Test
    fun changePassword() {
        member.changePassword("veryverysecret", passwordEncoder)

        assertThat(member.verifyPassword("veryverysecret", passwordEncoder)).isTrue
    }

    @Test
    fun isActive() {
        assertThat(member.isActive()).isFalse

        member.activate()

        assertThat(member.isActive()).isTrue

        member.deactivate()

        assertThat(member.isActive()).isFalse
    }

    @Test
    fun invalidEmail() {
        assertThatThrownBy { Member.register(createMemberRegisterRequest("invalid email"), passwordEncoder) }
            .isInstanceOf(IllegalArgumentException::class.java)

        Member.register(createMemberRegisterRequest(), passwordEncoder)
    }
}