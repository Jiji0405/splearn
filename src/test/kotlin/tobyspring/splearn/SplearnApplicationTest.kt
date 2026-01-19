package tobyspring.splearn

import org.junit.jupiter.api.Test
import org.mockito.Mockito.mockStatic
import org.mockito.kotlin.spy
import org.springframework.boot.SpringApplication
import org.springframework.context.ConfigurableApplicationContext


class SplearnApplicationTest {
    @Test
    fun run() {
        mockStatic(SpringApplication::class.java).use { mocked ->
            mocked.`when`<ConfigurableApplicationContext> { SpringApplication.run(SplearnApplication::class.java, *emptyArray()) }
                .thenReturn(spy())
            main(emptyArray())
            mocked.verify { SpringApplication.run(SplearnApplication::class.java, *emptyArray()) }
        }
    }
}