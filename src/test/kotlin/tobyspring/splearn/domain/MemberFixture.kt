package tobyspring.splearn.domain

fun createMemberRegisterRequest(email: String): MemberRegisterRequest = MemberRegisterRequest(email, "Charlie", "verysecret")
fun createMemberRegisterRequest(): MemberRegisterRequest = createMemberRegisterRequest("toby@splearn.com")

fun createPasswordEncoder(): PasswordEncoder = object : PasswordEncoder {
    override fun encode(password: String): String {
        return password.uppercase()
    }

    override fun matches(password: String, passwordHash: String): Boolean {
        return encode(password) == passwordHash
    }
}