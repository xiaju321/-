package com.example.licai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("yujing_jilu")
public class YujingJilu implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long jiaoyiJiluId;

    private Long yujingGuizeId;

    private String yujingDengji;

    private String yujingNeirong;

    private String chuliZhuangtai;

    private String chuliRen;

    private Date chuliShijian;

    private Date fashengShijian;

    private Long yonghuId;
}
