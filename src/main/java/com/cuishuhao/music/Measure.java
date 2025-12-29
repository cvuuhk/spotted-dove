package com.cuishuhao.music;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 小节
 */
@Getter
@Setter
@NoArgsConstructor
public class Measure {

    @JacksonXmlProperty(isAttribute = true)
    private String number;

    private Attributes attributes;

    private List<Note> note = new ArrayList<>();

    public void addNotes(Note... notes) {
        note.addAll(Arrays.asList(notes));
    }
}