package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("shishi_jiankong")
public class ShishiJiankong implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String zhibiaoMingcheng;

    private BigDecimal zhibiaoZhi;

    private String zhibiaoLeixing;

    private Date fashengShijian;

    private Date gengxinShijian;
}
