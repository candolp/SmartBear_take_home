package com.andela.smartbear.candolp.spoken_time.models;

import jakarta.persistence.*;


@Entity
@Table(name = "HOURS_TO_WORDS")
public class HoursToWord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "HOUR_VALUE", nullable = false)
    private Integer hourValue;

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


    public Integer getHourValue() {
        return hourValue;
    }

    public void setHourValue(Integer hourValue) {
        this.hourValue = hourValue;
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