package mk.ukim.finki.blizu.domain.validation

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidatorTest {
    @Test fun validEmail() = assertTrue(AuthValidator.isValidEmail("student@students.finki.ukim.mk"))
    @Test fun invalidEmail() = assertFalse(AuthValidator.isValidEmail("student@"))
    @Test fun shortPassword() = assertFalse(AuthValidator.isValidPassword("12345"))
    @Test fun okPassword() = assertTrue(AuthValidator.isValidPassword("123456"))
    @Test fun blankName() = assertFalse(AuthValidator.isValidName("   "))
}
