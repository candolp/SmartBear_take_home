package com.andela.smartbear.candolp.spoken_time.controllers;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import com.andela.smartbear.candolp.spoken_time.services.SpokenTimeRequestProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.profiles.active=test")
@AutoConfigureMockMvc
class TranslateTimeEndpointsIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HoursToWordRepo hoursToWordRepo;

    @Autowired
    private MinutesToWordRepo minutesToWordRepo;

    @Autowired
    private SpokenTimeRequestProcessor timeProcessor;


    @BeforeEach
    void setUp() {
        // Clear existing data
        hoursToWordRepo.deleteAll();
        minutesToWordRepo.deleteAll();

        // Setup test data
        setupTestData();
    }

    private void setupTestData() {
        // Setup hours
        HoursToWord hour12En = new HoursToWord();
        hour12En.setHourValue(12);
        hour12En.setLanguageCode("en");
        hour12En.setWordRepresentation("twelve");
        hoursToWordRepo.save(hour12En);

        HoursToWord hour0En = new HoursToWord();
        hour0En.setHourValue(0);
        hour0En.setLanguageCode("en");
        hour0En.setWordRepresentation("midnight");
        hoursToWordRepo.save(hour0En);

        HoursToWord hourMidnightEn = new HoursToWord();
        hourMidnightEn.setHourValue(1000);
        hourMidnightEn.setLanguageCode("en");
        hourMidnightEn.setWordRepresentation("midnight");
        hoursToWordRepo.save(hourMidnightEn);

        HoursToWord hourNoonEn = new HoursToWord();
        hourNoonEn.setHourValue(1200);
        hourNoonEn.setLanguageCode("en");
        hourNoonEn.setWordRepresentation("noon");
        hoursToWordRepo.save(hourNoonEn);

        // Setup minutes
        MinutesToWord minute30En = new MinutesToWord();
        minute30En.setMinuteValue(30);
        minute30En.setLanguageCode("en");
        minute30En.setWordRepresentation("thirty");
        minutesToWordRepo.save(minute30En);

        MinutesToWord minute0En = new MinutesToWord();
        minute0En.setMinuteValue(0);
        minute0En.setLanguageCode("en");
        minute0En.setWordRepresentation("o'clock");
        minutesToWordRepo.save(minute0En);

        // Add French translations
        HoursToWord hour12Fr = new HoursToWord();
        hour12Fr.setHourValue(12);
        hour12Fr.setLanguageCode("fr");
        hour12Fr.setWordRepresentation("douze");
        hoursToWordRepo.save(hour12Fr);

        MinutesToWord minute30Fr = new MinutesToWord();
        minute30Fr.setMinuteValue(30);
        minute30Fr.setLanguageCode("fr");
        minute30Fr.setWordRepresentation("trente");
        minutesToWordRepo.save(minute30Fr);

        HoursToWord hourMidnightFr = new HoursToWord();
        hourMidnightFr.setHourValue(1000);
        hourMidnightFr.setLanguageCode("fr");
        hourMidnightFr.setWordRepresentation("minuit");
        hoursToWordRepo.save(hourMidnightFr);

        HoursToWord hourNoonFr = new HoursToWord();
        hourNoonFr.setHourValue(1200);
        hourNoonFr.setLanguageCode("fr");
        hourNoonFr.setWordRepresentation("midi");
        hoursToWordRepo.save(hourNoonFr);

    }



    @Test
    @DisplayName("GET /api/time/ping should return service status")
    void ping_shouldReturnServiceStatus() throws Exception {
        mockMvc.perform(get("/api/time/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("Service is up and running!"));
    }

    @Test
    @DisplayName("GET /api/time/minutes/{languageCode} should return list of minutes")
    void getAllMinutes_shouldReturnListOfMinutes() throws Exception {
        // given
        String lang = "en";
        var response = new SpokenTimeResponse<>(true, "Success",List.of("one", "two"));
//        given(timeProcessor.getAllMinutes(lang)).willReturn(response);

        // when & then
        mockMvc.perform(get("/api/time/minutes/{languageCode}", lang))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data[0]").value("thirty"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }

    @Test
    @DisplayName("GET /api/time/minutes/{languageCode}/enriched should return enriched list of minutes")
    void getAllMinutesEnriched_shouldReturnEnrichedListOfMinutes() throws Exception {
        String lang = "en";
        mockMvc.perform(get("/api/time/minutes/{languageCode}/enriched", lang))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data[0].minuteValue").value(30))
                .andExpect(jsonPath("$.data[0].wordRepresentation").value("thirty"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }
//
    @Test
    @DisplayName("GET /api/time/hours/{languageCode} should return list of hours")
    void getAllHours_shouldReturnListOfHours() throws Exception {
        String lang = "en";
        mockMvc.perform(get("/api/time/hours/{languageCode}", lang))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data[0]").value("twelve"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }

    @Test
    @DisplayName("GET /api/time/hours/{languageCode}/enriched should return enriched list of hours")
    void getAllHoursEnriched_shouldReturnEnrichedListOfHours() throws Exception {
        String lang = "en";
        mockMvc.perform(get("/api/time/hours/{languageCode}/enriched", lang))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data[0].hourValue").value(12))
                .andExpect(jsonPath("$.data[0].wordRepresentation").value("twelve"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }

    @Test
    @DisplayName("GET /api/time/translate/{languageCode}?time=... should return spoken time")
    void translateTime_withRequestParam_shouldReturnSpokenTime() throws Exception {
        String lang = "en";
        String time = "12:30";
        mockMvc.perform(get("/api/time/translate/{languageCode}", lang).param("time", time))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("thirty twelve"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }

    @Test
    @DisplayName("GET /api/time/translate/{languageCode}/{hour}/{minute} should return spoken time")
    void translateTime_withPathVariables_shouldReturnSpokenTime() throws Exception {
        String lang = "fr";
        int hour = 0;
        int minute = 0;
        mockMvc.perform(get("/api/time/translate/{languageCode}/{hour}/{minute}", lang, hour, minute))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("minuit"))
                .andExpect(jsonPath("$.errors").isEmpty());
    }

    @Test
    @DisplayName("GET /api/time/translate/... should handle errors from service")
    void translateTime_whenServiceReturnsError_shouldReturnError() throws Exception {
        String lang = "fr";
        int hour = 99;
        int minute = 99;
        String errorMessage = "FAiled tp process request. Please try again later. ";
        mockMvc.perform(get("/api/time/translate/{languageCode}/{hour}/{minute}", lang, hour, minute))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data").isEmpty())
                .andExpect(jsonPath("$.message").value(errorMessage));
    }

    @Test
    @DisplayName("GET /api/time/translate/... should handle errors missing language from service")
    void translateTime_whenServiceReturnsError_shouldReturnLanguageError() throws Exception {
        String lang = "ru";
        int hour = 12;
        int minute = 30;
        String errorMessage = "Unsupported language: ru";
        mockMvc.perform(get("/api/time/translate/{languageCode}/{hour}/{minute}", lang, hour, minute))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.data").isEmpty())
                .andExpect(jsonPath("$.message").value(errorMessage));
    }
}