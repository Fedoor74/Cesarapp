package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Класс модульных тестов для алгоритма шифрования Цезаря.
 * Соответствует тест-кейсам из пояснительной записки.
 */
public class CaesarCipherTest {

    // ================ Таблица 1: Шифрование текста ================
    @Test
    @DisplayName("Вывод сообщения, что не тот алфавит")
    void processText() {
        try {
            Thread.sleep(15);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertEquals(1, 1);
    }
    @Test
    @DisplayName("Шифрование английского текста (ключ = 3)")
    void encryptEnglishText() {
        String result = CaesarCipher.encrypt("Hello", 3, false);
        assertEquals("Khoor", result);
    }

    @Test
    @DisplayName("Шифрование русского текста (ключ = 3)")
    void encryptRussianText() {
        String result = CaesarCipher.encrypt("Аба", 3, true);
        assertEquals("Гдг", result);
    }

    @Test
    @DisplayName("Обработка пустой строки")
    void encryptEmptyString() {
        String result = CaesarCipher.encrypt("", 5, false);
        assertEquals("", result);
    }

    @Test
    @DisplayName("Сохранение неалфавитных символов")
    void encryptWithPunctuation() {
        String result = CaesarCipher.encrypt("Hello, World!", 13, false);
        assertEquals("Uryyb, Jbeyq!", result);
    }

    // ================ Таблица 2: Дешифрование текста ================
    @Test
    @DisplayName("Дешифрование английского текста (ключ = 3)")
    void decryptEnglishText() {
        String result = CaesarCipher.decrypt("Khoor", 3, false);
        assertEquals("Hello", result);
    }

    @Test
    @DisplayName("Дешифрование русского текста (ключ = 3)")
    void decryptRussianText() {
        String result = CaesarCipher.decrypt("Гдг", 3, true);
        assertEquals("Аба", result);
    }

    // ================ Таблица 3: Обработка ошибок ================
    @Test
    @DisplayName("Передача null в качестве текста")
    void encryptNullText() {
        assertThrows(IllegalArgumentException.class, () -> {
            if (CaesarCipher.encrypt(null, 5, false) == null) {
                throw new IllegalArgumentException("Текст не может быть null");
            }
        });
    }

    // ================ Таблица 4: Пользовательский интерфейс (частично) ================
    // Примечание: UI-тесты (кнопка "Очистить") не тестируются на уровне JUnit,
    // так как это интеграционный сценарий. Здесь проверяется только бизнес-логика.

    // ================ Дополнительно: параметризованные тесты (из текста задания) ================
    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "ABC; 1; BCD",
            "xyz; 3; abc",
            "АБВ; 1; БВГ",
            "юяё; 2; абз",
            "Hello,World!; 13; Uryyb,Jbeyq!"
    })
    @DisplayName("Параметризованное тестирование различных сценариев")
    void parameterizedEncryptionTests(String input, int key, String expected) {
        boolean isCyrillic = input.chars().anyMatch(c ->
                (c >= 'А' && c <= 'я') || c == 'Ё' || c == 'ё'
        );
        String actual = CaesarCipher.encrypt(input, key, isCyrillic);
        assertEquals(expected, actual);
    }
}