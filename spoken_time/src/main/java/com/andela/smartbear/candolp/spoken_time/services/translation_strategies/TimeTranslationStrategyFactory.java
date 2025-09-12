package com.andela.smartbear.candolp.spoken_time.services.translation_strategies;

import com.andela.smartbear.candolp.spoken_time.services.translation_strategies.TimeTranslationStrategy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class TimeTranslationStrategyFactory {

    private final Map<String, TimeTranslationStrategy> strategyMap;

    public TimeTranslationStrategyFactory(List<TimeTranslationStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(TimeTranslationStrategy::getLanguageCode, Function.identity()));
    }

    public Optional<TimeTranslationStrategy> getStrategy(String languageCode) {
        return Optional.ofNullable(strategyMap.get(languageCode));
    }
}