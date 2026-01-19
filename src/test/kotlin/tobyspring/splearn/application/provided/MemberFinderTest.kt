package tobyspring.splearn.application.provided

import jakarta.persistence.EntityManager
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.transaction.annotation.Transactional
import org.springframework.transaction.support.TransactionTemplate
import tobyspring.splearn.SplearnTestConfiguration
import tobyspring.splearn.application.required.MemberJpaRepository
import tobyspring.splearn.domain.createMemberRegisterRequest

@SpringBootTest
@Transactional
@Import(SplearnTestConfiguration::class)
class MemberFinderTest(
    private val memberFinder: MemberFinder,
    private val memberRegister: MemberRegister,
    private val entityManager: EntityManager,
) {

    @Autowired
    lateinit var memberJpaRepository: MemberJpaRepository

    @Autowired
    lateinit var transactionTemplate: TransactionTemplate

    @Test
    fun find() {
        val member = memberRegister.register(createMemberRegisterRequest())

        entityManager.flush()
        entityManager.clear()

        val found = memberFinder.find(member.id)

        assertThat(member.id).isEqualTo(found.id)
    }

    @Test
    fun findFail() {
        assertThatThrownBy { memberFinder.find(999999L) }
                    .isInstanceOf(IllegalArgumentException::class.java)
    }
}