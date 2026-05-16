package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("beiwanglu")
public class Beiwanglu implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String shijianmingcheng;

    private String neirong;

    private String tixingriqi;

    private String tixingshijian;

    private String zhuangtai;

    private String beizhu;

    private Long yonghuId;
}
