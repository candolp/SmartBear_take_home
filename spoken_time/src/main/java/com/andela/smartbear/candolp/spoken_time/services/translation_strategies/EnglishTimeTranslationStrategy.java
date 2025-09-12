package com.andela.smartbear.candolp.spoken_time.services.translation_strategies;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import com.andela.smartbear.candolp.spoken_time.services.SpokenTimeRequestProcessor;
import com.andela.smartbear.candolp.spoken_time.utils.SpokenTimeInputStringConverter;
import com.andela.smartbear.candolp.spoken_time.validations.AvailableLanguageValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
class EnglishTimeTranslationStrategy extends BaseTimeTranslationStrategy {
    protected static final String LANG_CODE = "en";

    @Override
    public String getLanguageCode() {
        super.LANG_CODE = LANG_CODE;
        return LANG_CODE;
    }

    @Override
    public SpokenTimeResponse<List<String>> translateTime(SpokenTimeHourMinutes _time) {
        try {
            if (!AvailableLanguageValidation.isLanguageSupported(LANG_CODE)) {
                return new SpokenTimeResponse<>(List.of("Language not supported"));
            }

            LocalTime time = LocalTime.parse(_time.toString(), DateTimeFormatter.ofPattern("H:m"));

            if ((_time.getMinute() > 30 && _time.getMinute() < 35) ||
                    (_time.getMinute() == 0 && _time.getHour()==12 && _time.getHour() ==0)) {
                String message = "";
                Optional<HoursToWord> optional = hoursToWordRepo.findByHourValueAndLanguageCode(_time.getHour(), LANG_CODE);
                if (optional.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No " + LANG_CODE + " translation found for " + _time.getHour() + ":" + _time.getMinute()));
                }
                Optional<MinutesToWord> optionalMinutesToWord = minutesToWordRepo.findByMinuteValueAndLanguageCode(_time.getMinute(), LANG_CODE);

                if (optionalMinutesToWord.isEmpty()) {
                    return new SpokenTimeResponse<>(List.of("No " + LANG_CODE + "translation found for " + _time.getHour() + ":" + _time.getMinute()));
                }
                message = optional.get().getWordRepresentation() + " " + optionalMinutesToWord.get().getWordRepresentation();

                return new SpokenTimeResponse<>(true, message);

            }
            return super.translateTime(_time);

        } catch (Exception e) {
            SpokenTimeResponse<List<String>> response = new SpokenTimeResponse<>();
            response.setSuccess(false);
            response.setMessage("FAiled tp process request. Please try again later. ");
            response.setErrors(List.of(e.getMessage()));
            return response;
        }
    }
}
