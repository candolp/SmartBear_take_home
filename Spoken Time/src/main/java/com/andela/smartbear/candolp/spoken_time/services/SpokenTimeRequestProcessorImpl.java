package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class SpokenTimeRequestProcessorImpl implements SpokenTimeRequestProcessor{

    @Autowired
    private HoursToWordRepo hoursToWordRepo;
    @Autowired
    private MinutesToWordRepo minutesToWordRepo;


    /**
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> getAllMinutes(String languageCode) {
        return null;
    }

    /**
     * @param minutesToWord The MinutesToWord entity containing minute translation data
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> getAllMinutesEnriched(MinutesToWord minutesToWord) {
        return null;
    }

    /**
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> getAllHours(String languageCode) {
        return null;
    }

    /**
     * @param minutesToWord The MinutesToWord entity containing hour translation data
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> getAllHoursEnriched(MinutesToWord minutesToWord) {
        return null;
    }

    /**
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @param time         The time string to translate time should be any of hour:minutes,hour-minutes, hour/minute
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> translateTime(String languageCode, String time) {
        return null;
    }

    /**
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @param hour         The hour value (0-23)
     * @param minute       The minute value (0-59)
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> translateTime(String languageCode, int hour, int minute) {
        return null;
    }

    /**
     * @param languageCode          The two-letter language code (e.g., "en", "fr")
     * @param spokenTimeHourMinutes The SpokenTimeHourMinutes object containing hour and minute values
     * @return
     */
    @Override
    public SpokenTimeResponse<SpokenTimeResponse<List<String>>> translateTime(String languageCode, SpokenTimeHourMinutes spokenTimeHourMinutes) {
        return null;
    }
}
