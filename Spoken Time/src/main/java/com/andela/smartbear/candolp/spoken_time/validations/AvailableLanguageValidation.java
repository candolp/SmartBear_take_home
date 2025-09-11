package com.andela.smartbear.candolp.spoken_time.validations;

import java.util.Arrays;
import java.util.List;

public class AvailableLanguageValidation {

    private static final String ENGLISH_CODE = "en";
    private static final String FRENCH_CODE = "fr";
    private static final String SPANISH_CODE = "es";

    private static final List<String> SUPPORTED_LANGUAGES = Arrays.asList(
            ENGLISH_CODE,
            FRENCH_CODE,
            SPANISH_CODE
    );

    public static boolean isLanguageSupported(String languageCode) {
        return languageCode != null && SUPPORTED_LANGUAGES.contains(languageCode.toLowerCase());
    }

    public static List<String> getSupportedLanguages() {
        return SUPPORTED_LANGUAGES;
    }
}
