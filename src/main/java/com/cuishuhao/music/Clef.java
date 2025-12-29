package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 谱号
 */
@Getter
@Setter
@NoArgsConstructor
public class Clef {

    private String sign;

    private int line;

    public Clef(String sign, int line) {
        this.sign = sign;
        this.line = line;
    }
}