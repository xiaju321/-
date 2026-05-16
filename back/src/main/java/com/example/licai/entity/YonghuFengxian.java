package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("yonghu_fengxian")
public class YonghuFengxian implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long yonghuId;

    private String fengxianDengji;

    private BigDecimal fengxianFenshu;

    private BigDecimal zhoushiJine;

    private BigDecimal yuepiJine;

    private BigDecimal zuidaDanbiJine;

    private BigDecimal pingjunDanbiJine;

    private Integer yujingCishu;

    private Integer yichangCishu;

    private Date zuihouGengxin;

    private String beizhu;
}
