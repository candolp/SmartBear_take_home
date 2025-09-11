package com.andela.smartbear.candolp.spoken_time.repositories;

import com.andela.smartbear.candolp.spoken_time.models.HoursToWord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HoursToWordRepo extends JpaRepository<HoursToWord, Integer> {
    Optional<HoursToWord> findByHourValueAndLanguageCode(Integer hourValue, String languageCode);

    List<HoursToWord> findAllByLanguageCode(String languageCode);
}
