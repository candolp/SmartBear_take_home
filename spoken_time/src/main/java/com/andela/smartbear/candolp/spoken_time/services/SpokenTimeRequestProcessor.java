package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeHourMinutes;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;

import java.util.List;

/**
 * Interface for processing spoken time requests and translations.
 * Provides methods to retrieve and translate time-related information in different languages.
 */
public interface SpokenTimeRequestProcessor {
    /**
     * Retrieves all minutes representations for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return A SpokenTimeResponse containing a list of minute representations
     */
    SpokenTimeResponse<List<String>>getAllMinutes(String languageCode);


    SpokenTimeResponse<List<MinutesToWord>>getAllMinutesEnriched(String languageCode);

    /**
     * Retrieves all hours representations for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return A SpokenTimeResponse containing a list of hour representations
     */
    /**
     * Retrieves all hours representations for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return A SpokenTimeResponse containing a list of hour representations
     */
    SpokenTimeResponse<List<String>> getAllHours(String languageCode);

    /**
     * Retrieves all hours representations with additional enrichment data for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @return A SpokenTimeResponse containing a list of enriched hour representations
     */
    SpokenTimeResponse<List<HoursToWord>>getAllHoursEnriched(String languageCode);

    /**
     * Translates a time string into spoken representation for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @param time         The time string to translate time should be any of hour:minutes,hour-minutes, hour/minute
     * @return A SpokenTimeResponse containing a list of translated time representations
     */
    SpokenTimeResponse<List<String>>translateTime(String languageCode, String time);

    /**
     * Translates hour and minute values into spoken representation for a specified language.
     *
     * @param languageCode The two-letter language code (e.g., "en", "fr")
     * @param hour         The hour value (0-23)
     * @param minute       The minute value (0-59)
     * @return A SpokenTimeResponse containing a list of translated time representations
     */
    SpokenTimeResponse<List<String>>translateTime(String languageCode, int hour, int minute);
    

    /**
     * Translates time using SpokenTimeHourMinutes object into spoken representation for a specified language.
     *
     * @param languageCode          The two-letter language code (e.g., "en", "fr")
     * @param spokenTimeHourMinutes The SpokenTimeHourMinutes object containing hour and minute values
     * @return A SpokenTimeResponse containing a list of translated time representations
     */
    SpokenTimeResponse<List<String>>translateTime(String languageCode, SpokenTimeHourMinutes spokenTimeHourMinutes);
    
}
