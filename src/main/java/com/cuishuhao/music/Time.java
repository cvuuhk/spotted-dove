package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 拍号
 */
@Getter
@Setter
@NoArgsConstructor
public class Time {
    private int beats;

    private int beatType;

    public Time(int beats, int beatType) {
        this.beats = beats;
        this.beatType = beatType;
    }
}