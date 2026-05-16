package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("yonghu")
public class Yonghu implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String zhanghao;

    private String mima;

    private String xingming;

    private String xingbie;

    private String shouji;

    private String youxiang;

    private String zhiwei;

    private String fengxianDengji;

    private String jiaoyiLeixing;

    private String charuzhanghao;

    private String charuriqi;
}
