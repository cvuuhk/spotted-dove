package com.cuishuhao.music;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JacksonXmlRootElement(localName = "score-partwise")
public class ScorePartwise {

    @JacksonXmlProperty(isAttribute = true)
    private String version;

    private PartList partList;

    private List<Part> part = new ArrayList<>();

    public void addParts(Part... parts) {
        part.addAll(Arrays.asList(parts));
    }
}