package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@TableName("tongjifenxi")
public class Tongjifenxi implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String nianyuefen;

    private String xiangmumingcheng;

    private BigDecimal shourue;

    private BigDecimal zhichue;

    private BigDecimal jieyu;

    private String beizhu;

    private Long yonghuId;

    private Integer zongJiaoyiBishu;

    private Integer yujingCishu;
}
