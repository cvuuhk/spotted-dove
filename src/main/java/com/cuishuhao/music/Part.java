package com.cuishuhao.music;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 声部
 */
@Getter
@Setter
@NoArgsConstructor
public class Part {

    @JacksonXmlProperty(isAttribute = true)
    private String id;

    private List<Measure> measure = new ArrayList<>();

    public void addMeasures(Measure... measures) {
        measure.addAll(Arrays.asList(measures));
    }
}