package com.andela.smartbear.candolp.spoken_time.services.translation_strategies;

import org.springframework.stereotype.Service;

@Service
public class SpanishTimeTranslationStrategy extends BaseTimeTranslationStrategy{
    protected static final String LANG_CODE = "es";
    @Override
    public String getLanguageCode() {
        super.LANG_CODE = LANG_CODE;
        return LANG_CODE;
    }
}
