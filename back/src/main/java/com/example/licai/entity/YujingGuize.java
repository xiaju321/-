package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("yujing_guize")
public class YujingGuize implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String guizeMingcheng;

    private String guizeLeixing;

    private String yujingTiaojian;

    private String yujingDengji;

    private Integer shifouQiyong;

    private String beizhu;

    private String charuzhanghao;

    private String charuriqi;
}
