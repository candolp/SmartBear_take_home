package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import com.andela.smartbear.candolp.spoken_time.utils.SpokenTimeInputStringConverter;
import com.andela.smartbear.candolp.spoken_time.validations.AvailableLanguageValidation;
import com.andela.smartbear.candolp.spoken_time.validations.TimeValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
class SpokenTimeRequestProcessorImpl implements SpokenTimeRequestProcessor{

    @Autowired
    private HoursToWordRepo hoursToWordRepo;
    @Autowired
    private MinutesToWordRepo minutesToWordRepo;


    @Override
    public SpokenTimeResponse<List<String>> getAllMinutes(String languageCode) {
        if (!AvailableLanguageValidation.isLanguageSupported(languageCode)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }

        List<MinutesToWord> minutesToWords  = minutesToWordRepo.findALlByLanguageCode(languageCode);
        if (minutesToWords.isEmpty()){
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        List<String> words = minutesToWords.stream().map(MinutesToWord::getWordRepresentation).toList();
        return new SpokenTimeResponse<>(true, "found" + minutesToWords.size() + " translation for "+
                languageCode,  words);
    }

    @Override
    public SpokenTimeResponse<List<MinutesToWord>> getAllMinutesEnriched(String languageCode) {
        if (!AvailableLanguageValidation.isLanguageSupported(languageCode)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }
        List<MinutesToWord> minutesToWords  = minutesToWordRepo.findALlByLanguageCode(languageCode);
        if (minutesToWords.isEmpty()){
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        return new SpokenTimeResponse<>(true, "found" + minutesToWords.size() + " translation for "+
                languageCode,  minutesToWords);
    }

    @Override
    public SpokenTimeResponse<List<String>> getAllHours(String languageCode) {
        if (!AvailableLanguageValidation.isLanguageSupported(languageCode)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }

        List<HoursToWord> hoursToWords = hoursToWordRepo.findAllByLanguageCode(languageCode);
        if (hoursToWords.isEmpty()){
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }
        List<String> words = hoursToWords.stream().map(HoursToWord::getWordRepresentation).toList();

        return new SpokenTimeResponse<>(true, "found " + hoursToWords.size() + " translations for " + languageCode,words);
    }

    @Override
    public SpokenTimeResponse<List<HoursToWord>> getAllHoursEnriched(String languageCode) {
        if (!AvailableLanguageValidation.isLanguageSupported(languageCode)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }
        List<HoursToWord> hoursToWords = hoursToWordRepo.findAllByLanguageCode(languageCode);
        if (hoursToWords.isEmpty()){
            return new SpokenTimeResponse<>(List.of("No translation found for any time"));
        }

        return new SpokenTimeResponse<>(true, "found " + hoursToWords.size() + " translations for " + languageCode,hoursToWords);
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, String time) {
        try{
            SpokenTimeHourMinutes _time = new SpokenTimeInputStringConverter().convert(time);
            return translateTime(languageCode, _time);
        }catch (IllegalArgumentException e){
            return new SpokenTimeResponse<>(List.of(e.getMessage()));
        }
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, int hour, int minute) {
        return translateTime(languageCode, new SpokenTimeHourMinutes(hour, minute)) ;
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(String languageCode, SpokenTimeHourMinutes _time) {
        if (!AvailableLanguageValidation.isLanguageSupported(languageCode)) {
            return new SpokenTimeResponse<>(List.of("Language not supported"));
        }
        TimeValidator timeValidator = new TimeValidator();
        if (!timeValidator.isValidTime(_time)) {
            return new SpokenTimeResponse<>(List.of("Invalid time"));
        }

        if (_time.getHour() == 0 && _time.getMinute() == 0) {
            Optional<HoursToWord> optional = hoursToWordRepo.findByHourValueAndLanguageCode(1000, languageCode);
            if (optional.isEmpty()){
                return new SpokenTimeResponse<>(List.of("No translation found for 0:00"));
            }
            return new SpokenTimeResponse<>(true, optional.get().getWordRepresentation());
        }
        else if (_time.getHour() == 12 && _time.getMinute() == 0) {
            Optional<HoursToWord> optional = hoursToWordRepo.findByHourValueAndLanguageCode(1200, languageCode);
            if (optional.isEmpty()){
                return new SpokenTimeResponse<>(List.of("No translation found for 12:00"));
            }
            return new SpokenTimeResponse<>(true, optional.get().getWordRepresentation());
        }
        else {
            Optional<HoursToWord> optionalHoursToWord = hoursToWordRepo.findByHourValueAndLanguageCode(_time.getHour(), languageCode);

            if (optionalHoursToWord.isEmpty()){
                return new SpokenTimeResponse<>(List.of("No translation found for " + _time.getHour() + ":" + _time.getMinute()));
            }

            Optional<MinutesToWord> optionalMinutesToWord = minutesToWordRepo.findByMinuteValueAndLanguageCode(_time.getMinute(), languageCode);
            if (optionalMinutesToWord.isEmpty()){
                return new SpokenTimeResponse<>(List.of("No "+languageCode +"translation found for " + _time.getHour() + ":" + _time.getMinute()));
            }

            return new SpokenTimeResponse<>(true, optionalMinutesToWord.get().getWordRepresentation() + " "
                    + optionalHoursToWord.get().getWordRepresentation());
        }
    }
}
