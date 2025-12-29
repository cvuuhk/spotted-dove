package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 音符
 */
@Getter
@Setter
@NoArgsConstructor
public class Note {
    private Pitch pitch;
    private int duration;
    private String type;
}