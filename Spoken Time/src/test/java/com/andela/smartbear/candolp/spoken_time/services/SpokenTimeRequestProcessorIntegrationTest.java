package com.andela.smartbear.candolp.spoken_time.services;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import com.andela.smartbear.candolp.spoken_time.models.SpokenTimeResponse;
import com.andela.smartbear.candolp.spoken_time.repositories.HoursToWordRepo;
import com.andela.smartbear.candolp.spoken_time.repositories.MinutesToWordRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ComponentScan(basePackages = "com.andela.smartbear.candolp.spoken_time")
@ActiveProfiles("test")
class SpokenTimeRequestProcessorIntegrationTest {

    @Autowired
    private HoursToWordRepo hoursToWordRepo;

    @Autowired
    private MinutesToWordRepo minutesToWordRepo;

    @Autowired
    private SpokenTimeRequestProcessor spokenTimeRequestProcessor;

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
    void getAllMinutes_WithValidLanguage_ReturnsAllMinutes() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.getAllMinutes("en");

        // Assert
        assertTrue(response.isSuccess());
        assertTrue(response.getData().size() > 1);
        assertTrue(response.getData().contains("thirty"));
        assertTrue(response.getData().contains("o'clock"));
    }

    @Test
    void getAllHours_WithValidLanguage_ReturnsAllHours() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.getAllHours("en");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals(4, response.getData().size());
        assertTrue(response.getData().contains("twelve"));
        assertTrue(response.getData().contains("midnight"));
    }

    @Test
    void translateTime_WithMidnight_ReturnsCorrectTranslation() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.translateTime("en", "0:00");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("midnight", response.getMessage());
    }

    @Test
    void translateTime_WithNormalTime_ReturnsCorrectTranslation() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.translateTime("en", "12:30");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("thirty twelve", response.getMessage() );
    }

    @Test
    void translateTime_WithDifferentLanguage_ReturnsCorrectTranslation() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.translateTime("fr", "12:30");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("trente douze", response.getMessage());
    }

    @Test
    void translateTime_WithUnsupportedLanguage_ReturnsError() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.translateTime("es", "12:30");

        // Assert
        assertFalse(response.isSuccess());
        assertEquals("No translation found for 12:30", response.getErrors().get(0));
    }

    @Test
    void translateTime_WithMissingTranslation_ReturnsError() {
        // Act
        SpokenTimeResponse<List<String>> response = spokenTimeRequestProcessor.translateTime("en", "1:30");

        // Assert
        assertFalse(response.isSuccess());
        assertTrue(response.getErrors().get(0).contains("No translation found"));
    }

    @Test
    void getAllMinutesEnriched_WithValidLanguage_ReturnsEnrichedData() {
        // Act
        SpokenTimeResponse<List<MinutesToWord>> response = spokenTimeRequestProcessor.getAllMinutesEnriched("en");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals(2, response.getData().size());
        assertTrue(response.getData().stream()
                .anyMatch(m -> m.getMinuteValue() == 30 && m.getWordRepresentation().equals("thirty")));
        assertTrue(response.getData().stream()
                .anyMatch(m -> m.getMinuteValue() == 0 && m.getWordRepresentation().equals("o'clock")));
    }

    @Test
    void getAllHoursEnriched_WithValidLanguage_ReturnsEnrichedData() {
        // Act
        SpokenTimeResponse<List<HoursToWord>> response = spokenTimeRequestProcessor.getAllHoursEnriched("en");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals(4, response.getData().size());
        assertTrue(response.getData().stream()
                .anyMatch(h -> h.getHourValue() == 12 && h.getWordRepresentation().equals("twelve")));
        assertTrue(response.getData().stream()
                .anyMatch(h -> h.getHourValue() == 0 && h.getWordRepresentation().equals("midnight")));
    }
}