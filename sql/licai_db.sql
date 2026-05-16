-- 金融交易行为可视化监控系统 数据库表结构
-- 合并理财管理系统与交易监控功能
-- 创建日期：2026-05-14

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `licai_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE `licai_db`;

-- ----------------------------
-- 1. 用户表 (yonghu) - 添加风险监控字段
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `zhanghao` varchar(200) DEFAULT NULL COMMENT '账号',
  `mima` varchar(200) DEFAULT NULL COMMENT '密码',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shouji` varchar(200) DEFAULT NULL COMMENT '手机',
  `youxiang` varchar(200) DEFAULT NULL COMMENT '邮箱',
  `zhiwei` varchar(200) DEFAULT NULL COMMENT '职位',
  `fengxian_dengji` varchar(20) DEFAULT '低风险' COMMENT '风险等级(高风险/中风险/低风险)',
  `jiaoyi_leixing` varchar(50) DEFAULT '正常' COMMENT '交易类型(正常/关注/异常)',
  `charuzhanghao` varchar(200) DEFAULT NULL COMMENT '创建账号',
  `charuriqi` varchar(200) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表-金融交易监控系统';

-- ----------------------------
-- 2. 账单类型表 (zhangdanleixing)
-- ----------------------------
DROP TABLE IF EXISTS `zhangdanleixing`;
CREATE TABLE `zhangdanleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `zhangdanleixing` varchar(200) DEFAULT NULL COMMENT '账单类型(收入/支出)',
  `zhangdanleixingming` varchar(200) DEFAULT NULL COMMENT '类型名称',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='账单类型表';

-- ----------------------------
-- 3. 收入账单表 (shouruzhangdan)
-- ----------------------------
DROP TABLE IF EXISTS `shouruzhangdan`;
CREATE TABLE `shouruzhangdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `zhangdanmingcheng` varchar(200) DEFAULT NULL COMMENT '账单名称',
  `zhangdanleixing` bigint(20) DEFAULT NULL COMMENT '账单类型',
  `jine` decimal(15,2) DEFAULT NULL COMMENT '金额',
  `dengjiriqi` varchar(200) DEFAULT NULL COMMENT '登记日期',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `jiaoyi_zhuangtai` varchar(20) DEFAULT '已完成' COMMENT '交易状态(待处理/已完成/已取消/异常)',
  `jiaoyi_fangshi` varchar(50) DEFAULT NULL COMMENT '交易方式',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`),
  KEY `zhangdanleixing` (`zhangdanleixing`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收入账单表';

-- ----------------------------
-- 4. 支出账单表 (zhichuzhangdan)
-- ----------------------------
DROP TABLE IF EXISTS `zhichuzhangdan`;
CREATE TABLE `zhichuzhangdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `zhangdanmingcheng` varchar(200) DEFAULT NULL COMMENT '账单名称',
  `zhangdanleixing` bigint(20) DEFAULT NULL COMMENT '账单类型',
  `jine` decimal(15,2) DEFAULT NULL COMMENT '金额',
  `dengjiriqi` varchar(200) DEFAULT NULL COMMENT '登记日期',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `jiaoyi_zhuangtai` varchar(20) DEFAULT '已完成' COMMENT '交易状态(待处理/已完成/已取消/异常)',
  `jiaoyi_fangshi` varchar(50) DEFAULT NULL COMMENT '交易方式',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`),
  KEY `zhangdanleixing` (`zhangdanleixing`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='支出账单表';

-- ----------------------------
-- 5. 理财计划表 (licaijihua)
-- ----------------------------
DROP TABLE IF EXISTS `licaijihua`;
CREATE TABLE `licaijihua` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `jine` decimal(15,2) DEFAULT NULL COMMENT '计划金额',
  `leixing` varchar(200) DEFAULT NULL COMMENT '计划类型',
  `dangqianjindu` varchar(200) DEFAULT NULL COMMENT '当前进度',
  `kaishiriqi` varchar(200) DEFAULT NULL COMMENT '开始日期',
  `jiesuriqi` varchar(200) DEFAULT NULL COMMENT '结束日期',
  `zhuangtai` varchar(200) DEFAULT NULL COMMENT '状态(已完成/未完成)',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='理财计划表';

-- ----------------------------
-- 6. 统计分析表 (tongjifenxi)
-- ----------------------------
DROP TABLE IF EXISTS `tongjifenxi`;
CREATE TABLE `tongjifenxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `nianyuefen` varchar(200) DEFAULT NULL COMMENT '年月份',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `shourue` decimal(15,2) DEFAULT NULL COMMENT '收入额',
  `zhichue` decimal(15,2) DEFAULT NULL COMMENT '支出额',
  `jieyu` decimal(15,2) DEFAULT NULL COMMENT '结余',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `zong_jiaoyi_bishu` int(11) DEFAULT 0 COMMENT '总交易笔数',
  `yujing_cishu` int(11) DEFAULT 0 COMMENT '预警次数',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='统计分析表';

-- ----------------------------
-- 7. 备忘录表 (beiwanglu)
-- ----------------------------
DROP TABLE IF EXISTS `beiwanglu`;
CREATE TABLE `beiwanglu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `shijianmingcheng` varchar(200) DEFAULT NULL COMMENT '事件名称',
  `neirong` varchar(1000) DEFAULT NULL COMMENT '内容',
  `tixingriqi` varchar(200) DEFAULT NULL COMMENT '提醒日期',
  `tixingshijian` varchar(200) DEFAULT NULL COMMENT '提醒时间',
  `zhuangtai` varchar(200) DEFAULT NULL COMMENT '状态(已完成/未完成)',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='备忘录表';

-- ----------------------------
-- 8. 预警规则表 (yujing_guize) - 新增
-- ----------------------------
DROP TABLE IF EXISTS `yujing_guize`;
CREATE TABLE `yujing_guize` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `guize_mingcheng` varchar(200) DEFAULT NULL COMMENT '规则名称',
  `guize_leixing` varchar(50) DEFAULT NULL COMMENT '规则类型(大额交易/频繁交易/异常时间/异常地域)',
  `yujing_tiaojian` varchar(500) DEFAULT NULL COMMENT '预警条件(JSON格式)',
  `yujing_dengji` varchar(20) DEFAULT '提示' COMMENT '预警等级(提示/警告/严重)',
  `shifou_qiyong` tinyint(1) DEFAULT 1 COMMENT '是否启用(0否/1是)',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  `charuzhanghao` varchar(200) DEFAULT NULL COMMENT '创建账号',
  `charuriqi` varchar(200) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预警规则表';

-- ----------------------------
-- 9. 预警记录表 (yujing_jilu) - 新增
-- ----------------------------
DROP TABLE IF EXISTS `yujing_jilu`;
CREATE TABLE `yujing_jilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `jiaoyi_jilu_id` bigint(20) DEFAULT NULL COMMENT '关联交易记录ID',
  `yujing_guize_id` bigint(20) DEFAULT NULL COMMENT '触发预警规则ID',
  `yujing_dengji` varchar(20) DEFAULT NULL COMMENT '预警等级',
  `yujing_neirong` varchar(500) DEFAULT NULL COMMENT '预警内容',
  `chuli_zhuangtai` varchar(20) DEFAULT '待处理' COMMENT '处理状态(待处理/已确认/已误报)',
  `chuli_ren` varchar(200) DEFAULT NULL COMMENT '处理人',
  `chuli_shijian` datetime DEFAULT NULL COMMENT '处理时间',
  `chuli_jieguo` varchar(500) DEFAULT NULL COMMENT '处理结果',
  `fasheng_shijian` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '预警发生时间',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户ID',
  PRIMARY KEY (`id`),
  KEY `jiaoyi_jilu_id` (`jiaoyi_jilu_id`),
  KEY `yujing_guize_id` (`yujing_guize_id`),
  KEY `chuli_zhuangtai` (`chuli_zhuangtai`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预警记录表';

-- ----------------------------
-- 10. 用户风险档案表 (yonghu_fengxian) - 新增
-- ----------------------------
DROP TABLE IF EXISTS `yonghu_fengxian`;
CREATE TABLE `yonghu_fengxian` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `yonghu_id` bigint(20) DEFAULT NULL COMMENT '用户ID',
  `fengxian_dengji` varchar(20) DEFAULT NULL COMMENT '风险等级(高/中/低)',
  `fengxian_fenshu` decimal(5,2) DEFAULT 0 COMMENT '风险分数(0-100)',
  `zhoushi_jine` decimal(15,2) DEFAULT 0 COMMENT '周均交易金额',
  `yuepi_jine` decimal(15,2) DEFAULT 0 COMMENT '月均交易金额',
  `zuida_danbi_jine` decimal(15,2) DEFAULT 0 COMMENT '最大单笔交易金额',
  `pingjun_danbi_jine` decimal(15,2) DEFAULT 0 COMMENT '平均单笔交易金额',
  `yujing_cishu` int(11) DEFAULT 0 COMMENT '本月预警次数',
  `yichang_cishu` int(11) DEFAULT 0 COMMENT '本月异常交易次数',
  `zuihou_gengxin` datetime DEFAULT NULL COMMENT '最后更新时间',
  `beizhu` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `yonghu_id` (`yonghu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户风险档案表';

-- ----------------------------
-- 11. 实时监控数据表 (shishi_jiankong) - 新增
-- ----------------------------
DROP TABLE IF EXISTS `shishi_jiankong`;
CREATE TABLE `shishi_jiankong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `zhibiao_mingcheng` varchar(100) DEFAULT NULL COMMENT '指标名称',
  `zhibiao_zhi` decimal(15,2) DEFAULT NULL COMMENT '指标值',
  `zhibiao_leixing` varchar(50) DEFAULT NULL COMMENT '指标类型(交易笔数/金额/预警/异常)',
  `fasheng_shijian` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '发生时间',
  `gengxin_shijian` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `zhibiao_leixing` (`zhibiao_leixing`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实时监控数据表';

-- ----------------------------
-- 初始化账单类型数据
-- ----------------------------
INSERT INTO `zhangdanleixing` (`zhangdanleixing`, `zhangdanleixingming`, `beizhu`) VALUES
('收入', '工资', '主要工资收入'),
('收入', '奖金', '奖金收入'),
('收入', '投资收益', '投资产生的收益'),
('收入', '兼职收入', '兼职工作收入'),
('收入', '其他收入', '其他来源收入'),
('支出', '餐饮', '餐饮消费'),
('支出', '交通', '交通出行费用'),
('支出', '购物', '购物消费'),
('支出', '住房', '住房相关支出'),
('支出', '医疗', '医疗保健支出'),
('支出', '教育', '教育培训支出'),
('支出', '其他支出', '其他消费支出');

-- ----------------------------
-- 初始化用户数据
-- ----------------------------
INSERT INTO `yonghu` (`zhanghao`, `mima`, `xingming`, `xingbie`, `shouji`, `youxiang`, `zhiwei`, `fengxian_dengji`, `jiaoyi_leixing`, `charuzhanghao`, `charuriqi`) VALUES
('admin', '123456', '管理员', '男', '13800138000', 'admin@example.com', '管理员', '低风险', '正常', 'system', '2026-05-11'),
('user1', '123456', '张三', '男', '13800138001', 'zhangsan@example.com', '用户', '低风险', '正常', 'system', '2026-05-11'),
('user2', '123456', '李四', '女', '13800138002', 'lisi@example.com', '用户', '中风险', '关注', 'system', '2026-05-11'),
('user3', '123456', '王五', '男', '13800138003', 'wangwu@example.com', '用户', '高风险', '异常', 'system', '2026-05-11');

-- ----------------------------
-- 初始化收入账单数据
-- ----------------------------
INSERT INTO `shouruzhangdan` (`zhangdanmingcheng`, `zhangdanleixing`, `jine`, `dengjiriqi`, `beizhu`, `yonghu_id`, `jiaoyi_zhuangtai`, `jiaoyi_fangshi`) VALUES
('4月工资', 1, 12000.00, '2026-04-01', '4月份工资收入', 2, '已完成', '银行转账'),
('季度奖金', 2, 5000.00, '2026-04-15', '第一季度奖金', 2, '已完成', '银行转账'),
('股票收益', 3, 3000.00, '2026-04-20', '股票投资收益', 2, '已完成', '证券转账'),
('5月工资', 1, 12000.00, '2026-05-01', '5月份工资收入', 2, '已完成', '银行转账'),
('大额奖金', 2, 15000.00, '2026-05-10', '年终奖金', 4, '异常', '银行转账');

-- ----------------------------
-- 初始化支出账单数据
-- ----------------------------
INSERT INTO `zhichuzhangdan` (`zhangdanmingcheng`, `zhangdanleixing`, `jine`, `dengjiriqi`, `beizhu`, `yonghu_id`, `jiaoyi_zhuangtai`, `jiaoyi_fangshi`) VALUES
('餐饮支出', 6, 2500.00, '2026-04-01', '4月份餐饮开销', 2, '已完成', '支付宝'),
('交通费', 7, 800.00, '2026-04-05', '地铁和公交费', 2, '已完成', '地铁卡'),
('购物支出', 8, 1500.00, '2026-04-10', '衣物和日用品', 2, '已完成', '微信支付'),
('房租', 9, 4000.00, '2026-04-15', '4月房租', 2, '已完成', '银行转账'),
('医疗检查', 10, 500.00, '2026-04-20', '体检费用', 2, '已完成', '医保卡'),
('学习课程', 11, 1000.00, '2026-04-25', '在线课程费用', 2, '已完成', '支付宝'),
('餐饮支出', 6, 2000.00, '2026-05-01', '5月份餐饮开销', 2, '已完成', '支付宝'),
('交通充值', 7, 600.00, '2026-05-05', '公交卡充值', 2, '已完成', '微信支付'),
('大额购物', 8, 8999.00, '2026-05-12', '电子产品购买', 3, '异常', '支付宝'),
('境外消费', 8, 5000.00, '2026-05-11', '境外购物', 4, '异常', '信用卡');

-- ----------------------------
-- 初始化理财计划数据
-- ----------------------------
INSERT INTO `licaijihua` (`xiangmumingcheng`, `jine`, `leixing`, `dangqianjindu`, `kaishiriqi`, `jiesuriqi`, `zhuangtai`, `beizhu`, `yonghu_id`) VALUES
('基金定投', 50000.00, '基金', '已存20000', '2026-01-01', '2026-12-31', '未完成', '每月定投', 2),
('应急储备金', 30000.00, '存款', '已存25000', '2026-02-01', '2026-06-30', '未完成', '3个月生活费', 2),
('旅游基金', 10000.00, '存款', '已存10000', '2026-01-01', '2026-04-30', '已完成', '暑期旅游计划', 2),
('学习基金', 5000.00, '存款', '已存3000', '2026-03-01', '2026-08-31', '未完成', '技能培训费用', 2);

-- ----------------------------
-- 初始化统计分析数据
-- ----------------------------
INSERT INTO `tongjifenxi` (`nianyuefen`, `xiangmumingcheng`, `shourue`, `zhichue`, `jieyu`, `beizhu`, `yonghu_id`, `zong_jiaoyi_bishu`, `yujing_cishu`) VALUES
('2026-04', '4月统计', 20000.00, 10300.00, 9700.00, '4月收入支出统计', 2, 12, 0),
('2026-05', '5月统计', 12000.00, 2600.00, 9400.00, '5月收入支出统计', 2, 8, 1),
('2026-05', '风险统计', 20000.00, 13999.00, 6001.00, '高风险用户统计', 4, 3, 2);

-- ----------------------------
-- 初始化备忘录数据
-- ----------------------------
INSERT INTO `beiwanglu` (`shijianmingcheng`, `neirong`, `tixingriqi`, `tixingshijian`, `zhuangtai`, `beizhu`, `yonghu_id`) VALUES
('交房租', '每月15号交房租', '2026-05-15', '09:00:00', '未完成', '记得提前准备', 2),
('还信用卡', '5月20号还信用卡', '2026-05-20', '10:00:00', '未完成', '金额约2000元', 2),
('买理财产品', '关注一下理财市场', '2026-05-25', '14:00:00', '未完成', '看看有什么好产品', 2),
('体检预约', '预约下季度体检', '2026-06-01', '15:00:00', '未完成', '提前一个月预约', 2),
('交水电费', '查看水电账单', '2026-05-10', '08:00:00', '已完成', '已通过支付宝缴费', 2);

-- ----------------------------
-- 初始化预警规则数据
-- ----------------------------
INSERT INTO `yujing_guize` (`guize_mingcheng`, `guize_leixing`, `yujing_tiaojian`, `yujing_dengji`, `shifou_qiyong`, `beizhu`, `charuzhanghao`, `charuriqi`) VALUES
('单笔大额交易预警', '大额交易', '{"jine": 10000}', '警告', 1, '单笔交易超过1万元触发预警', 'admin', '2026-05-14'),
('日累计大额预警', '大额交易', '{"jine": 50000, "shiduan": "day"}', '严重', 1, '单日累计交易超过5万元触发预警', 'admin', '2026-05-14'),
('频繁交易预警', '频繁交易', '{"pinshu": 10, "shiduan": "hour"}', '提示', 1, '1小时内交易超过10次触发预警', 'admin', '2026-05-14'),
('深夜交易预警', '异常时间', '{"kaishi": "22:00", "jieshu": "06:00"}', '警告', 1, '深夜22点至凌晨6点交易触发预警', 'admin', '2026-05-14'),
('异常地域预警', '异常地域', '{"diqu": ["境外", "高风险地区"]}', '严重', 1, '涉及高风险地区的交易触发预警', 'admin', '2026-05-14');

-- ----------------------------
-- 初始化预警记录数据
-- ----------------------------
INSERT INTO `yujing_jilu` (`jiaoyi_jilu_id`, `yujing_guize_id`, `yujing_dengji`, `yujing_neirong`, `chuli_zhuangtai`, `fasheng_shijian`, `yonghu_id`) VALUES
(5, 1, '警告', '用户王五单笔交易15000元，触发大额交易预警', '待处理', '2026-05-10 10:00:00', 4),
(10, 1, '警告', '用户李四单笔交易8999元，接近大额预警阈值', '待处理', '2026-05-12 18:30:00', 3),
(11, 5, '严重', '用户王五在境外发生交易5000元，触发异常地域预警', '待处理', '2026-05-11 15:00:00', 4),
(2, 4, '警告', '用户张三在深夜23:55发生交易，触发异常时间预警', '待处理', '2026-05-11 23:55:00', 2);

-- ----------------------------
-- 初始化用户风险档案数据
-- ----------------------------
INSERT INTO `yonghu_fengxian` (`yonghu_id`, `fengxian_dengji`, `fengxian_fenshu`, `zhoushi_jine`, `yuepi_jine`, `zuida_danbi_jine`, `pingjun_danbi_jine`, `yujing_cishu`, `yichang_cishu`, `zuihou_gengxin`, `beizhu`) VALUES
(2, '低风险', 15.5, 18500.00, 75000.00, 12000.00, 256.00, 0, 0, '2026-05-14 20:00:00', '正常用户，交易行为稳定'),
(3, '中风险', 55.0, 12500.00, 50000.00, 8999.00, 1500.00, 1, 1, '2026-05-14 20:00:00', '存在异常交易记录，需关注'),
(4, '高风险', 85.0, 28000.00, 112000.00, 15000.00, 7500.00, 2, 2, '2026-05-14 20:00:00', '频繁发生异常交易，建议重点监控');

-- ----------------------------
-- 初始化实时监控数据
-- ----------------------------
INSERT INTO `shishi_jiankong` (`zhibiao_mingcheng`, `zhibiao_zhi`, `zhibiao_leixing`, `fasheng_shijian`) VALUES
('今日交易笔数', 15.00, '交易笔数', '2026-05-14 20:00:00'),
('今日交易金额', 57669.50, '交易金额', '2026-05-14 20:00:00'),
('待处理预警', 4.00, '预警', '2026-05-14 20:00:00'),
('异常交易数', 3.00, '异常', '2026-05-14 20:00:00'),
('高风险用户', 1.00, '用户风险', '2026-05-14 20:00:00'),
('中风险用户', 1.00, '用户风险', '2026-05-14 20:00:00'),
('低风险用户', 2.00, '用户风险', '2026-05-14 20:00:00');
