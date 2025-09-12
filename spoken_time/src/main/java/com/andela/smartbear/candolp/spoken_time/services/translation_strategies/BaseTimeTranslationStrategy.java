package com.andela.smartbear.candolp.spoken_time.services.translation_strategies;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import com.andela.smartbear.candolp.spoken_time.utils.SpokenTimeInputStringConverter;
import com.andela.smartbear.candolp.spoken_time.validations.AvailableLanguageValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
abstract class BaseTimeTranslationStrategy implements TimeTranslationStrategy {

    protected  String LANG_CODE = "";

    @Autowired
    protected HoursToWordRepo hoursToWordRepo;
    @Autowired
    protected MinutesToWordRepo minutesToWordRepo;


    @Override
    public abstract String getLanguageCode();

    @Override
    public SpokenTimeResponse<List<String>> getAllMinutes() {


        List<MinutesToWord> minutesToWords = minutesToWordRepo.findALlByLanguageCode(LANG_CODE);
        if (minutesToWords.isEmpty()) {
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        List<String> words = minutesToWords.stream().map(MinutesToWord::getWordRepresentation).toList();
        return new SpokenTimeResponse<>(true, "found" + minutesToWords.size() + " translation for " +
                LANG_CODE, words);
    }

    @Override
    public SpokenTimeResponse<List<MinutesToWord>> getAllMinutesEnriched() {
        List<MinutesToWord> minutesToWords = minutesToWordRepo.findALlByLanguageCode(LANG_CODE);
        if (minutesToWords.isEmpty()) {
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        return new SpokenTimeResponse<>(true, "found" + minutesToWords.size() + " translation for " +
                LANG_CODE, minutesToWords);
    }

    @Override
    public SpokenTimeResponse<List<String>> getAllHours() {
        if (!AvailableLanguageValidation.isLanguageSupported(LANG_CODE)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }

        List<HoursToWord> hoursToWords = hoursToWordRepo.findAllByLanguageCode(LANG_CODE);
        if (hoursToWords.isEmpty()) {
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        List<String> words = hoursToWords.stream().map(HoursToWord::getWordRepresentation).toList();

        return new SpokenTimeResponse<>(true, "found " + hoursToWords.size() + " translations for " + LANG_CODE, words);
    }

    @Override
    public SpokenTimeResponse<List<HoursToWord>> getAllHoursEnriched() {
        if (!AvailableLanguageValidation.isLanguageSupported(LANG_CODE)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }
        List<HoursToWord> hoursToWords = hoursToWordRepo.findAllByLanguageCode(LANG_CODE);
        if (hoursToWords.isEmpty()) {
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }

        return new SpokenTimeResponse<>(true, "found " + hoursToWords.size() + " translations for " + LANG_CODE, hoursToWords);
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime( String time) {
        try {
            SpokenTimeHourMinutes _time = new SpokenTimeInputStringConverter().convert(time);
            return translateTime( _time);
        } catch (IllegalArgumentException e) {
            return new SpokenTimeResponse<>(List.of(e.getMessage()));
        }
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime( int hour, int minute) {
        return translateTime( new SpokenTimeHourMinutes(hour, minute));
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime( SpokenTimeHourMinutes _time) {
        try {

            LocalTime time = LocalTime.parse(_time.toString(), DateTimeFormatter.ofPattern("H:m"));
            int hour = time.getHour();
            if (time.getMinute() > 30 ) {
                hour += 1;
            }

            if (_time.getHour() == 0 && _time.getMinute() == 0) {
                Optional<HoursToWord> optional = hoursToWordRepo.findByHourValueAndLanguageCode(1000, LANG_CODE);
                if (optional.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No translation found for 0:00"));
                }
                return new SpokenTimeResponse<>(true, optional.get().getWordRepresentation());
            } else if (_time.getHour() == 12 && _time.getMinute() == 0) {
                Optional<HoursToWord> optional = hoursToWordRepo.findByHourValueAndLanguageCode(1200, LANG_CODE);
                if (optional.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No translation found for 12:00"));
                }
                return new SpokenTimeResponse<>(true, optional.get().getWordRepresentation());
            } else {
                Optional<HoursToWord> optionalHoursToWord = hoursToWordRepo.findByHourValueAndLanguageCode(hour, LANG_CODE);

                if (optionalHoursToWord.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No translation found for " + _time.getHour() + ":" + _time.getMinute()));
                }

                Optional<MinutesToWord> optionalMinutesToWord = minutesToWordRepo.findByMinuteValueAndLanguageCode(_time.getMinute(), LANG_CODE);
                if (optionalMinutesToWord.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No " + LANG_CODE + "translation found for " + _time.getHour() + ":" + _time.getMinute()));
                }

                return new SpokenTimeResponse<>(true, optionalMinutesToWord.get().getWordRepresentation() + " "
                        + optionalHoursToWord.get().getWordRepresentation());
            }
        } catch (Exception e) {
            SpokenTimeResponse<List<String>> response = new SpokenTimeResponse<>();
            response.setSuccess(false);
            response.setMessage("FAiled tp process request. Please try again later. ");
            response.setErrors(List.of(e.getMessage()));
            return response;
        }
    }
}
