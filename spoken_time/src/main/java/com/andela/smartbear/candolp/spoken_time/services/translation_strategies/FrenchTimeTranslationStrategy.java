package com.andela.smartbear.candolp.spoken_time.services.translation_strategies;

import org.springframework.stereotype.Service;

@Service
public class FrenchTimeTranslationStrategy extends BaseTimeTranslationStrategy {
    protected static final String LANG_CODE = "fr";

    @Override
    public String getLanguageCode() {
        super.LANG_CODE = LANG_CODE;
        return LANG_CODE;
    }
}
