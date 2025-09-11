package com.andela.smartbear.candolp.spoken_time.models;

import jakarta.persistence.*;

@Entity
@Table(name = "MINUTES_TO_WORDS")
public class MinutesToWord extends BaseEntity {

    @Column(name = "MINUTE_VALUE", nullable = false)
    private Integer minuteValue;

    @Column(name = "LANGUAGE_CODE", nullable = false, length = 2)
    private String languageCode;

    @Column(name = "WORD_REPRESENTATION", nullable = false, length = 100)
    private String wordRepresentation;

}