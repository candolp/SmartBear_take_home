package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class SpokenTimeRequestProcessorImpl implements SpokenTimeRequestProcessor{

    @Override
    public SpokenTimeResponse<List<String>> getAllMinutes(String languageCode) {
        return null;
    }


    @Override
    public SpokenTimeResponse<List<String>> getAllMinutesEnriched(MinutesToWord minutesToWord) {
        return null;
    }


    @Override
    public SpokenTimeResponse<List<String>> getAllHours(String languageCode) {
        return null;
    }


    @Override
    public SpokenTimeResponse<List<String>> getAllHoursEnriched(MinutesToWord minutesToWord) {
        return null;
    }


    @Override
    public SpokenTimeResponse<List<String>> TranslateTime(String languageCode, String time) {
        return null;
    }


    @Override
    public SpokenTimeResponse<List<String>> TranslateTime(String languageCode, int hour, int minute) {
        return null;
    }
}
