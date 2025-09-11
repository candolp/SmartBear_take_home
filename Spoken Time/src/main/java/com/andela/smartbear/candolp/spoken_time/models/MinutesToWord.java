package com.andela.smartbear.candolp.spoken_time.models;

import jakarta.persistence.*;

@Entity
@Table(name = "MINUTES_TO_WORDS")
public class MinutesToWord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "MINUTE_VALUE", nullable = false)
    private Integer minuteValue;

    @Column(name = "LANGUAGE_CODE", nullable = false, length = 2)
    private String languageCode;

    @Column(name = "WORD_REPRESENTATION", nullable = false, length = 100)
    private String wordRepresentation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public Integer getMinuteValue() {
        return minuteValue;
    }

    public void setMinuteValue(Integer minuteValue) {
        this.minuteValue = minuteValue;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public String getWordRepresentation() {
        return wordRepresentation;
    }

    public void setWordRepresentation(String wordRepresentation) {
        this.wordRepresentation = wordRepresentation;
    }
}