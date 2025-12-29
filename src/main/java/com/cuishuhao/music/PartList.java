package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PartList {

    private List<ScorePart> scorePart = new ArrayList<>();

    public void addScoreParts(ScorePart... scoreParts) {
        scorePart.addAll(Arrays.asList(scoreParts));
    }
}