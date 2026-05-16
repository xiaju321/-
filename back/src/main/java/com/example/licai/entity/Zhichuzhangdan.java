package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@TableName("zhichuzhangdan")
public class Zhichuzhangdan implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String zhangdanmingcheng;

    private Long zhangdanleixing;

    private BigDecimal jine;

    private String dengjiriqi;

    private String beizhu;

    private Long yonghuId;

    private String jiaoyiZhuangtai;

    private String jiaoyiFangshi;
}
