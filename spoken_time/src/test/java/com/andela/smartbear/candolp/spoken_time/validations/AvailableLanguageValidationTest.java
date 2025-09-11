package com.andela.smartbear.candolp.spoken_time.validations;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AvailableLanguageValidationTest {

    @Test
    void testIsLanguageSupported_ValidLanguages() {
        // Test all supported languages
        assertTrue(AvailableLanguageValidation.isLanguageSupported("en"));
        assertTrue(AvailableLanguageValidation.isLanguageSupported("fr"));
        assertTrue(AvailableLanguageValidation.isLanguageSupported("es"));

        // Test case insensitivity
        assertTrue(AvailableLanguageValidation.isLanguageSupported("EN"));
        assertTrue(AvailableLanguageValidation.isLanguageSupported("Fr"));
        assertTrue(AvailableLanguageValidation.isLanguageSupported("ES"));
    }

    @Test
    void testIsLanguageSupported_InvalidLanguages() {
        // Test invalid language codes
        assertFalse(AvailableLanguageValidation.isLanguageSupported("de")); // German
        assertFalse(AvailableLanguageValidation.isLanguageSupported("it")); // Italian
        assertFalse(AvailableLanguageValidation.isLanguageSupported("ru")); // Russian

        // Test null and empty values
        assertFalse(AvailableLanguageValidation.isLanguageSupported(null));
        assertFalse(AvailableLanguageValidation.isLanguageSupported(""));
        assertFalse(AvailableLanguageValidation.isLanguageSupported("   "));

        // Test invalid formats
        assertFalse(AvailableLanguageValidation.isLanguageSupported("eng"));
        assertFalse(AvailableLanguageValidation.isLanguageSupported("e"));
        assertFalse(AvailableLanguageValidation.isLanguageSupported("123"));
    }

    @Test
    void testGetSupportedLanguages() {
        var supportedLanguages = AvailableLanguageValidation.getSupportedLanguages();

        // Test list contents
        assertNotNull(supportedLanguages);
        assertEquals(3, supportedLanguages.size());
        assertTrue(supportedLanguages.contains("en"));
        assertTrue(supportedLanguages.contains("fr"));
        assertTrue(supportedLanguages.contains("es"));

        // Verify list is unmodifiable (optional test)
        assertThrows(UnsupportedOperationException.class, () ->
                supportedLanguages.add("de")
        );
    }
}