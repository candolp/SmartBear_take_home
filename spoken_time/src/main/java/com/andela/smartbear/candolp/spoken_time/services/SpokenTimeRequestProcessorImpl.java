package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.services.translation_strategies.TimeTranslationStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpokenTimeRequestProcessorImpl implements SpokenTimeRequestProcessor {

    private final TimeTranslationStrategyFactory factory;

    public SpokenTimeRequestProcessorImpl(TimeTranslationStrategyFactory factory) {
        this.factory = factory;
    }

    @Override
    public SpokenTimeResponse<List<String>> getAllMinutes(String languageCode) {
        return factory.getStrategy(languageCode)
                .map(s -> s.getAllMinutes())
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }

    @Override
    public SpokenTimeResponse<List<MinutesToWord>> getAllMinutesEnriched(String languageCode) {
        return factory.getStrategy(languageCode)
                .map(s -> s.getAllMinutesEnriched())
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }

    @Override
    public SpokenTimeResponse<List<String>> getAllHours(String languageCode) {
        return factory.getStrategy(languageCode)
                .map(s -> s.getAllHours())
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }

    @Override
    public SpokenTimeResponse<List<HoursToWord>> getAllHoursEnriched(String languageCode) {
        return factory.getStrategy(languageCode)
                .map(s -> s.getAllHoursEnriched())
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, String time) {
        try {
            String[] parts = time.split(":");
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);
            return translateTime(languageCode, hour, minute);
        } catch (Exception e) {
            return new SpokenTimeResponse<>(false, "Invalid time format. Please use HH:mm.");
        }
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, int hour, int minute) {
        return factory.getStrategy(languageCode)
                .map(s -> s.translateTime(hour, minute))
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, SpokenTimeHourMinutes spokenTimeHourMinutes) {
        return factory.getStrategy(languageCode)
                .map(s -> s.translateTime(spokenTimeHourMinutes))
                .orElse(new SpokenTimeResponse<>(false, "Unsupported language: " + languageCode));
    }
}