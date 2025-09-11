package com.andela.smartbear.candolp.spoken_time.models;

import jakarta.persistence.*;


@Entity
@Table(name = "HOURS_TO_WORDS")
public class HoursToWord extends BaseEntity {

    @Column(name = "HOUR_VALUE", nullable = false)
    private Integer hourValue;

    @Column(name = "LANGUAGE_CODE", nullable = false, length = 2)
    private String languageCode;

    @Column(name = "WORD_REPRESENTATION", nullable = false, length = 100)
    private String wordRepresentation;

}