package tobyspring.splearn.application.required

import jakarta.persistence.EntityManager
import org.assertj.core.api.Assertions
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.hibernate.Hibernate
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import org.springframework.transaction.support.TransactionTemplate
import tobyspring.splearn.domain.Email
import tobyspring.splearn.domain.Member
import tobyspring.splearn.domain.createMemberRegisterRequest
import tobyspring.splearn.domain.createPasswordEncoder

@DataJpaTest
class MemberRepositoryTest {
    @Autowired
    lateinit var memberRepository: MemberRepository

    @Autowired
    lateinit var entityManager: EntityManager

    @Test
    fun createMember() {
        val member = Member.register(createMemberRegisterRequest(), createPasswordEncoder())

        memberRepository.save(member)
        entityManager.flush()

        assertThat(member.id).isNotEqualTo(0L)
    }

    @Test
    fun duplicateEmailFail() {
        val member = Member.register(createMemberRegisterRequest(), createPasswordEncoder())
        memberRepository.save(member)

        val member2 = Member.register(createMemberRegisterRequest(), createPasswordEncoder())
        assertThatThrownBy { memberRepository.save(member2) }.isInstanceOf(DataIntegrityViolationException::class.java)
    }
}