package com.persagy.apccontrol.basic.model.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 同步数据标识
 *
 * @author yuyao
 */
@Data
public class SynDTO implements Serializable {

    /**
     * 序列化版本号。
     */
    @Serial
    private static final long serialVersionUID = 1L;
}
