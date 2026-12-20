package mk.ukim.finki.blizu.domain.validation

/** Проверки на формите за најава и регистрација (без Android зависности, за unit тестови). */
object AuthValidator {
    const val MIN_PASSWORD_LENGTH = 6
    private val EMAIL = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isValidEmail(email: String) = EMAIL.matches(email.trim())
    fun isValidPassword(password: String) = password.length >= MIN_PASSWORD_LENGTH
    fun isValidName(name: String) = name.isNotBlank()
}
