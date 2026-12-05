package io.github.siqueiracaiooo.helpdesk.validators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CpfValidatorTest {

    @Test
    void shouldReturnTrueForValidCpf() {
        assertTrue(CpfValidator.isValidCpf("52998224725")); //Valid cpf
    }
    @Test
    void shouldReturnFalseForInvalidCpf() {
        assertFalse(CpfValidator.isValidCpf("12345678900")); //invalid cpf
    }

    @Test
    void shouldReturnTrueForValidPonctuationCpf() {
        assertTrue(CpfValidator.isValidCpf("529.982.247-25")); //valid cpf with ponctuation
    }

    @Test
    void shouldReturnFalseForInvalidPonctuationCpf() {
        assertFalse(CpfValidator.isValidCpf("123.456.789-00"));//invalid cpf with ponctuation
    }

    @Test
    void shouldReturnFalseForSameDigits() {
        assertFalse(CpfValidator.isValidCpf("11111111111"));//invalid cpf with repeated digits
    }

    @Test
    void shouldTrowExceptionForNullCpf(){
        assertThrows(IllegalArgumentException.class, () -> CpfValidator.normalizeCpf(null));
    }

    @Test
    void shouldReturnNormalizedCpf(){
        String result = CpfValidator.validateAndNormalize("529.982.247-25");
        assertEquals("52998224725", result);
    }
}
