package com.andela.smartbear.candolp.spoken_time.repositories;

import com.andela.smartbear.candolp.spoken_time.models.MinutesToWord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MinutesToWordRepo extends JpaRepository<MinutesToWord, Integer> {
    Optional<MinutesToWord> findByMinuteValueAndLanguageCode(Integer minuteValue, String languageCode);

    List<MinutesToWord> findALlByLanguageCode(String languageCode);
}
