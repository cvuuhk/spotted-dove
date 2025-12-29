package com.cuishuhao.music;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ScorePart {

    @JacksonXmlProperty(isAttribute = true)
    private String id;

    private String partName;

    public ScorePart(String id, String partName) {
        this.id = id;
        this.partName = partName;
    }
}