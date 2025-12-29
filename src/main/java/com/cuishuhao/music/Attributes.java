package com.cuishuhao.music;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 属性
 */
@Getter
@Setter
@NoArgsConstructor
public class Attributes {

    private int divisions;

    /**
     * 调号
     */
    private Key key;

    /**
     * 拍号
     */
    private Time time;

    /**
     * 谱号
     */
    private Clef clef;
}