package tobyspring.splearn.application.provided

import jakarta.persistence.EntityManager
import jakarta.validation.ConstraintViolationException
import org.assertj.core.api.Assertions
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.transaction.annotation.Transactional
import tobyspring.splearn.SplearnTestConfiguration
import tobyspring.splearn.domain.DuplicateEmailException
import tobyspring.splearn.domain.Email
import tobyspring.splearn.domain.Member
import tobyspring.splearn.domain.MemberRegisterRequest
import tobyspring.splearn.domain.MemberStatus
import tobyspring.splearn.domain.createMemberRegisterRequest

@SpringBootTest
@Transactional
@Import(SplearnTestConfiguration::class)
//@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class MemberRegisterTest(private val memberRegister: MemberRegister, private val entityManager: EntityManager) {
    @Test
    fun register() {
        val member = memberRegister.register(createMemberRegisterRequest())

        println(member.toString())

        assertThat(member.id).isNotEqualTo(0L)
        assertThat(member.status).isEqualTo(MemberStatus.PENDING)
    }

    @Test
    fun duplicateEmailFail() {
        memberRegister.register(createMemberRegisterRequest())

        assertThatThrownBy { memberRegister.register(createMemberRegisterRequest()) }
            .isInstanceOf(DuplicateEmailException::class.java)
    }

    @Test
    fun activate() {
        var member = memberRegister.register(createMemberRegisterRequest())

        entityManager.flush()
        entityManager.clear()

        member = memberRegister.activate(member.id)

        entityManager.flush()

        assertThat(member.status).isEqualTo(MemberStatus.ACTIVE)
    }

    @Test
    fun memberRegisterRequestFail() {
        val invalid = MemberRegisterRequest("toby@splearn.com", "Toby", "secret")

        assertThatThrownBy { memberRegister.register(invalid) }
            .isInstanceOf(ConstraintViolationException::class.java)
    }
}