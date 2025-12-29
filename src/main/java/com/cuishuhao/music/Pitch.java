package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 音高
 */
@Getter
@Setter
@NoArgsConstructor
public class Pitch {

    /**
     * 音级
     */
    private String step;

    /**
     * 八度
     */
    private int octave;

    public Pitch(String step, int octave) {
        this.step = step;
        this.octave = octave;
    }
}