package org.chumin.codegenerator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Юнит-тесты сервиса {@link PromoService}.
 * <p>
 * Проверяем инварианты формата: длина 8, base36 верхним регистром,
 * корректность контрольного символа и вариативность результата.
 */
class PromoServiceTest {

    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final PromoService svc = new PromoService();

    @Test
    @DisplayName("Код должен быть длиной 8 и состоять из [0-9A-Z]")
    void code_hasLength8_and_Base36Uppercase() {
        String code = svc.generateCode();
        assertEquals(8, code.length(), "Ожидалась длина 8");

        for (char c : code.toCharArray()) {
            assertTrue(ALPHABET.indexOf(c) >= 0,
                    () -> "Недопустимый символ: " + c);
        }
        assertEquals(code, code.toUpperCase(), "Код должен быть в верхнем регистре");
    }

    @RepeatedTest(5)
    @DisplayName("Первые 7 символов — тело; 8-й — корректная checksum (sum % 36)")
    void checksum_isValid() {
        String code = svc.generateCode();
        String body = code.substring(0, 7);
        char check = code.charAt(7);

        int sum = 0;
        for (char c : body.toCharArray()) {
            sum += c;
        }
        char expected = ALPHABET.charAt(sum % ALPHABET.length());

        assertEquals(expected, check,
                () -> "Неверная checksum: ожидалось " + expected + ", получено " + check);
    }

    @Test
    @DisplayName("Два вызова часто дают разные коды (не детерминированно)")
    void codes_shouldVary() {
        String a = svc.generateCode();
        String b = svc.generateCode();
        // формально возможны совпадения, но вероятность мала
        assertNotEquals(a, b, "Два кода подряд неожиданно совпали");
    }
}
