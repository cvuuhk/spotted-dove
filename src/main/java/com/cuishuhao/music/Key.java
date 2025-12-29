package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 调号
 */
@Getter
@Setter
@NoArgsConstructor
public class Key {
    private int fifths;

    public Key(int fifths) {
        this.fifths = fifths;
    }
}