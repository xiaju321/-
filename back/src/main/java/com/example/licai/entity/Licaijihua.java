package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@TableName("licaijihua")
public class Licaijihua implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String xiangmumingcheng;

    private BigDecimal jine;

    private String leixing;

    private String dangqianjindu;

    private String kaishiriqi;

    private String jiesuriqi;

    private String zhuangtai;

    private String beizhu;

    private Long yonghuId;
}
