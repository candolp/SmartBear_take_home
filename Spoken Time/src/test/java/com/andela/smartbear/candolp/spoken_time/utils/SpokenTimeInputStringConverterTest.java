package com.andela.smartbear.candolp.spoken_time.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpokenTimeInputStringConverterTest {

    private SpokenTimeInputStringConverter converter;

    @BeforeEach
    void setUp() {
        converter = new SpokenTimeInputStringConverter();
    }

    @Test
    void shouldConvertColonSeparatedTime() {
        assertEquals("12:30", converter.convert("12:30").toString());
        assertEquals("9:45", converter.convert("9:45").toString());
    }

    @Test
    void shouldConvertHyphenSeparatedTime() {
        assertEquals("14:15", converter.convert("14-15").toString());
        assertEquals("8:5", converter.convert("8-5").toString());
    }

    @Test
    void shouldConvertSlashSeparatedTime() {
        assertEquals("23:59", converter.convert("23/59").toString());
        assertEquals("1:1", converter.convert("1/1").toString());
    }

    @Test
    void shouldThrowExceptionForInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () ->
                converter.convert("invalid"));
    }
}