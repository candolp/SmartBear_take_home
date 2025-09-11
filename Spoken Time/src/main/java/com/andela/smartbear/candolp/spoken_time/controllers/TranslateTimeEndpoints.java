package com.andela.smartbear.candolp.spoken_time.controllers;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.services.SpokenTimeRequestProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/time")
public class TranslateTimeEndpoints {

    @Autowired
    private final SpokenTimeRequestProcessor timeProcessor;

    public TranslateTimeEndpoints(SpokenTimeRequestProcessor timeProcessor) {
        this.timeProcessor = timeProcessor;
    }

    @GetMapping("/ping")
    public String ping() {
        return "Service is up and running!";
    }


    @GetMapping("/minutes/{languageCode}")
    public SpokenTimeResponse<List<String>> getAllMinutes(@PathVariable String languageCode) {
        return timeProcessor.getAllMinutes(languageCode);
    }

    @GetMapping("/minutes/{languageCode}/enriched")
    public SpokenTimeResponse<List<MinutesToWord>> getAllMinutesEnriched(@PathVariable String languageCode) {
        return timeProcessor.getAllMinutesEnriched(languageCode);
    }

    @GetMapping("/hours/{languageCode}")
    public SpokenTimeResponse<List<String>> getAllHours(@PathVariable String languageCode) {
        return timeProcessor.getAllHours(languageCode);
    }

    @GetMapping("/hours/{languageCode}/enriched")
    public SpokenTimeResponse<List<HoursToWord>> getAllHoursEnriched(@PathVariable String languageCode) {
        return timeProcessor.getAllHoursEnriched(languageCode);
    }

    @GetMapping("/translate/{languageCode}")
    public SpokenTimeResponse<List<String>> translateTime(
            @PathVariable String languageCode,
            @RequestParam String time) {
        return timeProcessor.translateTime(languageCode, time);
    }

    @GetMapping("/translate/{languageCode}/{hour}/{minute}")
    public SpokenTimeResponse<List<String>> translateTime(
            @PathVariable String languageCode,
            @PathVariable int hour,
            @PathVariable int minute) {
        return timeProcessor.translateTime(languageCode, hour, minute);
    }
}
